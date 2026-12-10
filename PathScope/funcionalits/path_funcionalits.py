from pathlib import Path
from text_colors.colors import color


def _resolve_path(way_path):
    return Path.cwd() if way_path == "" else Path(way_path)


def readpath(way_path):
    print("\nARCHIVES")
    # nothing address
    # it will show the current path and files
    if way_path == "":
        way_path = Path.cwd()
        print(f"Current path: {color['yellow']}{way_path}{color['clear']}")
        #print(list(way_path.iterdir()))
        for item in way_path.iterdir():
            prefix = f"{color['blue']}[DIR]{color['clear']} " if item.is_dir() else "-> "
            print(f"{prefix}{color['green']}{item.name}{color['clear']}")
        print()

    else:
        way_path = Path(way_path)
        #wrong address
        if not way_path.exists():
            print(f"{color['red']}Way is wrong or does not exist{color['clear']}\n")

        #correct address
        elif way_path.exists():
            if not way_path.is_dir():
                print(f"{color['red']}The informed path is a file, not a directory!{color['clear']}\n")
                return

            print(f"Current path: {color['yellow']}{way_path}{color['clear']}")
            #print(list(way_path.iterdir()))
            for item in way_path.iterdir():
                prefix = f"{color['blue']}[DIR]{color['clear']} " if item.is_dir() else "-> "
                print(f"{prefix}{color['green']}{item.name}{color['clear']}")
            print()


def getarchives(way_path):
    extensions = [".jpg", ".png", ".bmp", ".txt", ".pdf", ".mobi", ".gif"]
    files = [item for item in way_path.iterdir() if item.is_file()]
    total_matched = 0

    for ext in extensions:
        matched_files = [f for f in files if f.suffix.lower() == ext]
        total_matched += len(matched_files)

        print(f"{color['cyan']}{ext.upper()}{color['clear']} ({len(matched_files)})")
        if matched_files:
            for file in matched_files:
                print(f"-> {color['green']}{file.name}{color['clear']}")
        else:
            print(f"{color['gray']}No files found{color['clear']}")

        print("=" * 30)

    print(f"Total files in directory: {color['yellow']}{len(files)}{color['clear']}")
    print(f"Total categorized files: {color['green']}{total_matched}{color['clear']}\n")


def filereport(way_path):
    print("\nARCHIVES")

    # nothing address
    # it will show the current path and files
    if way_path == "":
        way_path = Path.cwd()
        print(f"Analyzing path: {color['yellow']}{way_path}{color['clear']}\n")
        getarchives(way_path)

    else:
        way_path = Path(way_path)
        #wrong address
        if not way_path.exists():
            print(f"{color['red']}Way is wrong or does not exist{color['clear']}\n")

        #correct address
        elif way_path.exists():
            if not way_path.is_dir():
                print(f"{color['red']}The informed path is a file, not a directory!{color['clear']}\n")
                return

            print(f"Analyzing path: {color['yellow']}{way_path}{color['clear']}\n")
            getarchives(way_path)


def create_folder(way_path, folder_name):
    print("\nCREATE FOLDER")
    base_path = _resolve_path(way_path)

    #wrong address
    if not base_path.exists() or not base_path.is_dir():
        print(f"{color['red']}Base path does not exist or is not a directory!{color['clear']}\n")
        return

    if not folder_name:
        print(f"{color['red']}Folder name cannot be empty!{color['clear']}\n")
        return

    #correct address
    new_folder = base_path / folder_name
    if new_folder.exists():
        print(f"{color['yellow']}Folder '{folder_name}' already exists!{color['clear']}\n")
    else:
        new_folder.mkdir(parents=True)
        print(f"{color['green']}Folder '{new_folder}' created successfully!{color['clear']}\n")