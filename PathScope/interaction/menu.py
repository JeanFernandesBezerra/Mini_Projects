from text_colors.colors import color


def show_header():
    print(f"{color['bold']}{' File Manager ':=^30}{color['clear']}")


def show_menu():
    show_header()
    print("1 - Read path\n2 - Show file report\n3 - Create new folder\n4 - exit")
    return input("Enter your choice: ").strip()


def ask_path(prompt_text="Enter your path (press Enter for current folder): "):
    return input(prompt_text).strip()