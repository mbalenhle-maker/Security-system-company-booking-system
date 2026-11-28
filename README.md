# Security-system-company-booking-system

A Java desktop simulator that helps a small security company stop missing emergency callouts.

## The problem

A family friend of mine runs a small security company in South Africa. He installs and repairs gate automation, garage door motors, electric fencing, CCTV, intercoms and access control. He is good at his job, but he is a one-man operation who also runs a side business, so he is often on a job site or busy elsewhere and cannot answer his phone.

That is a real problem in this industry. When a gate is stuck open or someone is locked out of their garage, a customer cannot wait. If they cannot reach him, they call someone else. Some of those customers never come back, and the company's growth stays limited because it depends on repeat customers and referrals.

## What I found

I researched how competing companies operate and what customers actually care about. Customers want a fast response, good communication and a fix that works the first time. Many competitors answer this with a call centre and a 24-hour hotline, which a small business cannot afford. My hypothesis was that customers buy trust before technical skill, and that speed of response matters more than price.

## The solution

Instead of relying on a phone call, a customer submits a booking form:

- Fills in their contact details and what kind of customer they are
- Chooses a service (garage door, gate or CCTV), which changes the questions asked
- Answers factual questions that decide whether it is an emergency, such as whether the property is currently unsecured
- Picks the date they need the service

Each booking is saved to a CSV file the owner can open in Excel, emergencies are flagged, and the simulator prints an alert for the owner when an emergency comes in. Nothing is missed, even when he cannot pick up.

## Design

**Use case diagram**

- [Use case diagram](diagram%20(6).pdf)

**Class diagram**

- [Class diagram](diagram.pdf)

**Sequence diagram**

- [Sequence diagram](diagram%20(7).pdf)

## How to run it

1. Compile all `.java` files in the folder.
2. Run `BookingSimulator`.
3. Submitted bookings are added to `bookings.csv`.

## Built with

Java and Swing, using inheritance (an abstract `ProblemCategory` with a subclass for each service), encapsulation, and file I/O.

## Future work

This is the first step toward a full company website. Planned next:

- A dashboard for the owner that lists bookings with emergencies at the top
- Real SMS or WhatsApp alerts instead of a console message
- Photo attachments with a booking
- Maintenance reminders and a digital service history for each customer
- Follow-up messages after a job asking for a review
- Invoicing after an inspection

## Status

Work in progress. 
