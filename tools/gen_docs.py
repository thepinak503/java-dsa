#!/usr/bin/env python3
"""Generate documentation indexes for the DSA repository.

This script scans the repository structure and generates:
- docs/topic-index.md: Alphabetical listing of all topics
- docs/difficulty-index.md: Topics grouped by difficulty level
- docs/progress.md: Completion status checklist
"""

import os
import re
from pathlib import Path

REPO_ROOT = Path(__file__).parent.parent
DOCS_DIR = REPO_ROOT / "docs"

CURRICULUM = {
    "stage00": ("Getting Started", "00", "docs"),
    "stage01": ("Java Fundamentals", "01", "docs"),
    "stage02": ("Object-Oriented Programming", "02", "docs"),
    "stage03": ("Math Foundations", "03", "docs"),
    "stage04": ("Arrays and Strings", "04", "code"),
    "stage05": ("Complexity Analysis", "05", "docs"),
    "stage06": ("Searching and Sorting", "06", "code"),
    "stage07": ("Recursion and Divide-Conquer", "07", "code"),
    "stage08": ("Backtracking", "08", "code"),
    "stage09": ("Linear Data Structures", "09", "code"),
    "stage10": ("Hashing", "10", "code"),
    "stage11": ("Trees and BST", "11", "code"),
    "stage12": ("Heaps and Priority Queues", "12", "code"),
    "stage13": ("Tries", "13", "code"),
    "stage14": ("Greedy Algorithms", "14", "code"),
    "stage15": ("Graph Algorithms", "15", "code"),
    "stage16": ("Dynamic Programming", "16", "code"),
    "stage17": ("Range Queries", "17", "code"),
    "stage18": ("Advanced Algorithms", "18", "code"),
    "stage19": ("Interview Practice", "19", "code"),
    "stage20": ("Advanced Java", "20", "code"),
}

def get_stages():
    return sorted(CURRICULUM.keys())

def scan_topic_folder(stage_name):
    """Scan a topics folder and return list of (number, title, slug) tuples."""
    stage_folder = REPO_ROOT / "topics" / stage_name
    if not stage_folder.exists():
        return []
    topics = []
    for topic_dir in sorted(stage_folder.iterdir()):
        if topic_dir.is_dir():
            name = topic_dir.name
            match = re.match(r'^(\d{2})-(.+)$', name)
            if match:
                num, slug = match.groups()
                readme = topic_dir / "README.md"
                title = slug.replace('-', ' ').title()
                topics.append((num, slug, title))
    return topics

def check_file_status(path, check_content=False):
    """Check if a file exists and returns status."""
    return "Implemented" if path.exists() else "Not started"

def check_java_status(stage):
    """Check if Java code exists for a stage."""
    main_path = REPO_ROOT / "src" / "main" / "java" / "com" / "dsa" / stage
    test_path = REPO_ROOT / "src" / "test" / "java" / "com" / "dsa" / stage
    
    if not main_path.exists():
        return "Not started"
    
    java_files = list(main_path.rglob("*.java"))
    test_files = list(test_path.rglob("*Test.java")) if test_path.exists() else []
    
    if java_files and test_files:
        return "Tested"
    elif java_files:
        return "Implemented"
    return "Not started"

def extract_difficulty(readme_path):
    """Extract difficulty from practice problems table."""
    if not readme_path.exists():
        return None
    content = readme_path.read_text()
    match = re.search(r'\| Problem \| Difficulty \|', content)
    if match:
        difficulties = re.findall(r'\| [^|]+ \| (Easy|Medium|Hard) \|', content)
        if difficulties:
            return max(set(difficulties), key=difficulties.count)
    return None

def generate_topic_index():
    """Generate the topic-index.md file."""
    lines = ["# Topic Index", "\n", "Alphabetical listing of all topics with difficulty levels.\n"]
    
    all_topics = []
    for stage in get_stages():
        topics = scan_topic_folder(stage)
        for num, slug, title in topics:
            readme_path = REPO_ROOT / "topics" / stage / f"{num}-{slug}" / "README.md"
            difficulty = extract_difficulty(readme_path) or "N/A"
            java_status = check_java_status(stage) if java_status != "Not started" else "N/A"
            all_topics.append((title, stage, num, slug, difficulty, java_status))
    
    all_topics.sort(key=lambda x: x[0])
    
    lines.append("## All Topics\n")
    lines.append("| Topic | Stage | # | Path | Difficulty | Code |")
    lines.append("|-------|-------|---|------|------------|------|")
    
    for title, stage, num, slug, diff, status in all_topics:
        stage_name = CURRICULUM.get(stage, (stage, "", ""))[0]
        diff_display = diff if diff != "N/A" else "—"
        lines.append(f"| {title} | {stage_name} | {num} | [{slug}](../topics/{stage}/{num}-{slug}/) | {diff_display} | {status} |")
    
    (DOCS_DIR / "topic-index.md").write_text("\n".join(lines))

def generate_difficulty_index():
    """Generate the difficulty-index.md file."""
    easy, medium, hard = [], [], []
    
    for stage in get_stages():
        topics = scan_topic_folder(stage)
        for num, slug, title in topics:
            readme_path = REPO_ROOT / "topics" / stage / f"{num}-{slug}" / "README.md"
            difficulty = extract_difficulty(readme_path)
            path = f"[{slug}](../topics/{stage}/{num}-{slug}/)"
            
            if difficulty == "Easy":
                easy.append((title, path))
            elif difficulty == "Medium":
                medium.append((title, path))
            elif difficulty == "Hard":
                hard.append((title, path))
    
    lines = ["# Difficulty Index", "\n"]
    
    lines.append("## Easy Problems")
    lines.append("\n```markdown")
    lines.extend([f"| {t} | {p} |" for t, p in easy if easy])
    lines.append("```")
    lines.append(f"\n({len(easy)} problems)")
    
    lines.append("\n## Medium Problems")
    lines.append("\n```markdown")
    lines.extend([f"| {t} | {p} |" for t, p in medium if medium])
    lines.append("```")
    lines.append(f"\n({len(medium)} problems)")
    
    lines.append("\n## Hard Problems")
    lines.append("\n```markdown")
    lines.extend([f"| {t} | {p} |" for t, p in hard if hard])
    lines.append("```")
    lines.append(f"\n({len(hard)} problems)")
    
    (DOCS_DIR / "difficulty-index.md").write_text("\n".join(lines))

def generate_progress():
    """Generate the progress.md file."""
    lines = ["# DSA Study Progress", "\n"]
    lines.append("## How to Use This Tracker")
    lines.append("- **Not started**: Topic folder exists, no code")
    lines.append("- **In progress**: Code partially implemented")
    lines.append("- **Implemented**: All .java files written and compiling")
    lines.append("- **Tested**: All tests pass (`mvn test`)")
    lines.append("- **Reviewed**: Manually verified correctness\n")
    
    total_implemented = 0
    total_tested = 0
    
    lines.append("## Progress by Stage\n")
    lines.append("| Stage | Topics | Status | Tested |")
    lines.append("|-------|--------|--------|--------|")
    
    for stage in get_stages():
        name, num, _ = CURRICULUM.get(stage, (stage, "", ""))
        topics = scan_topic_folder(stage)
        topic_count = len(topics)
        
        status = check_java_status(stage)
        tested_count = len(list((REPO_ROOT / "src" / "test" / "java" / "com" / "dsa").rglob("*Test.java"))) if status in ("Implemented", "Tested") else 0
        
        if status == "Tested":
            total_tested += topic_count
            total_implemented += topic_count
        elif status == "Implemented":
            total_implemented += topic_count
        
        status_display = "✅" if status == "Tested" else "🚧" if status == "Implemented" else "📋"
        lines.append(f"| Stage {num}: {name} | {topic_count} | {status_display} | {tested_count} tests |")
    
    lines.append(f"\n**Overall Progress**: {total_implemented}/{sum(len(scan_topic_folder(s)) for s in get_stages())} topics implemented")
    lines.append(f"**Test Coverage**: {total_tested}/{total_implemented} topics tested")
    
    (DOCS_DIR / "progress.md").write_text("\n".join(lines))

def main():
    """Generate all documentation indexes."""
    DOCS_DIR.mkdir(exist_ok=True)
    print("Generating topic-index.md...")
    generate_topic_index()
    print("Generating difficulty-index.md...")
    generate_difficulty_index()
    print("Generating progress.md...")
    generate_progress()
    print("Done!")

if __name__ == "__main__":
    main()