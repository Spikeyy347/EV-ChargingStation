# Glossary – EV Charging Network

- **Team members:** Leonhard Czinke, Jan Lechner, Tijana Pavic, Blerta Ismajli
- **Group:** 1
- **Course:** Requirements Engineering Project
- **Version:** 1.0

| Term | Definition | Synonyms |
|------|------------|----------|
| **Owner** | The Owner is the private entrepreneur who operates the Charging Network (Charge Point Operator). The Owner manages Charging Stations, Charge Points and Prices and can read the Network Status List and the Transaction History of every Customer. | CPO, Charge Point Operator, private entrepreneur |
| **Customer** | A Customer is a registered person who uses the Charging Network to top up the Balance, read the Network Status List, charge a Vehicle and review the Transaction History. | Client |
| **Customer Account** | A Customer Account is the account of a Customer that contains personal data, User Credentials and the Balance. It is created by Registration. | Account, Client Account |
| **Registration** | Registration is the process in which a person creates a Customer Account and thereby becomes a Customer. Only registered Customers can charge. | register |
| **Password\*** | A Password is a confidential character string that protects the Customer Account against unauthorised access. | – |
| **Balance** | The Balance is the prepaid amount of money currently available on a Customer Account. It is increased by Top-ups and reduced by Charging Session Costs. A Charging Session can only be started with a positive Balance (prepaid system). | balance, prepaid account |
| **Top-up** | A Top-up is a Transaction in which a Customer adds money to the Balance in advance, before charging (prepaid). | top up, deposit |
| **Payment Method\*** | A Payment Method is the means (e.g. credit card, PayPal, bank transfer) a Customer uses to pay for a Top-up. | – |
| **Charging Network** | The Charging Network is the entirety of all Charging Stations and Charge Points operated by the Owner and managed in the system. | EV Charging Network, network |
| **Charging Station** | A Charging Station is a location of the Charging Network with one or more Charge Points (currently 2 to 5). Prices are defined per Charging Station and apply to all of its Charge Points. | location, site, station, electric charging station, EV-Charging-Station |
| **Charge Point** | A Charge Point is a single charging bay at a Charging Station where exactly one Vehicle can be charged at a time. Each Charge Point has one Charging Mode and one Operating Status. | EVSE, charging point, charging bay, charging unit, EV-Charge-Point |
| **Charging Mode** | The Charging Mode states whether a Charge Point charges with alternating current (AC) or direct current (DC). Prices depend on the Charging Mode. | type (AC / DC) |
| **Operating Status** | The Operating Status is the current state of a Charge Point: available, occupied or out of order. | state, status, current status |
| **Network Status List** | The Network Status List is the list that shows, for each Charging Station, the currently valid Prices and the Operating Status of each of its Charge Points. It can be read by the Owner and by Customers at any time. | list, status list |
| **Price** | A Price is the amount charged for a charging service at a Charging Station. Each Charging Station has four Prices: Energy Price AC, Energy Price DC, Parking Price AC and Parking Price DC. The Owner can change Prices at any time; different Charging Stations can have different Prices at the same time. For a Charging Session, the Prices valid at its start always apply. | station price, price for the charging services, parking price per minute |
| **Vehicle** | A Vehicle is the electric vehicle a Customer charges at a Charge Point. | electric vehicle, EV |
| **Charging Session** | A Charging Session is the process from the start to the end of charging a Vehicle at a Charge Point. It records Charging Station, Charge Point, Charging Mode, Charging Time and Charged Energy and uses the Prices valid at its start. | loading process, charging process, load energy |
| **Charged Energy** | Charged Energy is the amount of electrical energy in kWh transferred to the Vehicle during a Charging Session; live Charged Energy is the value shown while the session is running. | loaded energy, charged energy (kWh) |
| **Charging Time** | Charging Time is the duration of a Charging Session in minutes. | duration of use, charging time (minutes) |
| **Transaction** | A Transaction is a single entry on the Customer Account that changes the Balance: a Top-up (+) or Charging Session Costs (−). | – |
| **Transaction History** | The Transaction History is the date-sorted list of all Transactions of a Customer Account (Top-ups and Charging Sessions with Charging Station, Charge Point, Charging Mode, Charging Time, Charged Energy and Charging Session Costs) together with the current Balance. It can be read by the Customer and by the Owner at any time. | EV-Charging-Ledger, Account-Activity, transaction-history |
| **Filter\*** | A Filter restricts a list to entries that meet a criterion, e.g. the Network Status List by Charging Mode or by available Charge Points, or the Transaction History by date. | – |
| **Reservation\*** | A Reservation is the booking of a specific Charge Point by a Customer for a defined period of time. | – |

\* Term not contained in the customer needs; introduced by the team for login and Backlog items.
