#color_ favorite = "blue"
#  attempt in range (3);
#guess = input("Enter guess my favorite color"))
#if guess == color_favorite:
#print("correct")
#else:
#if guess == "green:"
#print("close")
#else:
#print("wrong


name_of_user = input("Enter a name:")

user_option_one = "yes"
total = 0

while user_option_one == "yes":


    product_name = input("Enter product name: ")

    quantity_of_product = float(input(f"Enter quantity of {product_name}: "))
        
    price_of_product = float(input(f"Enter price of {product_name}: "))

    user_option_one = input("add another product (yes/no):")

    amount = quantity_of_product * price_of_product

    total = total + amount
            

    if user_option_one.lower() == "no":
        print(total)
        break
#        else:
#        print("Thank you for your service")
#        print("final total:," total)s
#






