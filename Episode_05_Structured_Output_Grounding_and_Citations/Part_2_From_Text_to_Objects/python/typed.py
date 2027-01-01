from enum import Enum
from pathlib import Path

import anthropic
from pydantic import BaseModel, Field

client = anthropic.Anthropic()


class Sport(Enum):
    YOGA = "YOGA"
    BOXING = "BOXING"
    DANCE = "DANCE"
    PILATES = "PILATES"


class Booking(BaseModel):
    sport: Sport
    start: str = Field(
        description="The day and the time, for example: MONDAY 18:30"
    )
    places: int


class Order(BaseModel):
    customer: str
    bookings: list[Booking]


MESSAGE = """Hello! I'd like yoga on Monday at 6 in the evening, for me and my brother.
And boxing on Wednesday at half past seven in the morning, only for me.
Thank you, Sara"""


def read(name):
    file = Path(name + ".json")
    if not file.exists():
        prompt = "Read this message of a customer.\n\n" + MESSAGE
        answer = client.messages.parse(
            model="claude-haiku-5-5",
            max_tokens=4000,
            messages=[{"role": "user", "content": prompt}],
            output_format=Order,
        )
        file.write_text(answer.parsed_output.model_dump_json())
    return Order.model_validate_json(file.read_text())


def show(order):
    print("customer:", order.customer)
    for booking in order.bookings:
        print(f"{booking.sport.value} | {booking.start} | {booking.places}")


# Step 1: an answer that is already an object
order = read("order")
show(order)

# Step 2: a description for one field
show(read("order-described"))

# Step 3: our code works with the types
places = 0
for booking in order.bookings:
    places += booking.places
    if booking.sport == Sport.BOXING:
        print("Bring your boxing gloves!")
print(f"places: {places}, price: {places * 9} euros")
