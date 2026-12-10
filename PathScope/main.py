from text_colors.colors import *
from interaction.menu import show_menu, ask_path
from funcionalits.path_funcionalits import *

while(True):
    choose = show_menu()

    if choose == "4":
        print("Closing program...")
        break

    if choose not in ("1", "2", "3"):
        print(f"{color['red']}Invalid choose!{color['clear']}\n")
        continue

    way_path = ask_path()
    match choose:
        case "1":
            # print("Reading path...")
            readpath(way_path)

        case "2":
            # print("Showing file type")
            filereport(way_path)

        case "3":
            # print("Creating folder...")
            folder_name = ask_path("Enter the new folder name: ")
            create_folder(way_path, folder_name)

        case _:
            print(f"{color['red']}Invalid choose!{color['clear']}")