# Kafka_Producer_Consumer
✅ APACHE KAFKA – COMPLETE INTERVIEW NOTES (BASIC → ADVANCED) 1. What is Apache Kafka? (Core Definition)  Apache Kafka is a distributed, fault-tolerant, high-throughput, event-streaming platform used for:  Real-time data pipelines  Event-driven microservices  Log aggregation  Stream processing  Kafka is:  Pull-based (consumers poll)  Append-only com
Kafka is:

Pull-based (consumers poll)

Append-only commit log

Horizontally scalable

Durable (disk-based)

2. Core Kafka Architecture (Must-Know Diagram)
         ┌────────────┐
         │  Producer  │
         └─────┬──────┘
               │
               ▼
        ┌─────────────────┐
        │   Kafka Broker  │
        │  (Topic + Log)  │
        └─────────────────┘
               │
               ▼
         ┌────────────┐
         │  Consumer  │
         └────────────┘


Now with Cluster & Partitions:

                 Kafka Cluster
        ┌──────────┬──────────┬──────────┐
        │ Broker 1 │ Broker 2 │ Broker 3 │
        └────┬─────┴────┬─────┴────┬─────┘
             │          │          │
        ┌────────┐  ┌────────┐  ┌────────┐
        │ Part-0 │  │ Part-1 │  │ Part-2 │   ← Topic: orders
        └────────┘  └────────┘  └────────┘

3. Kafka Key Terminologies (Interview Mandatory)
Term	Meaning
Broker	A Kafka server
Topic	Logical message stream
Partition	Physical storage unit of a topic
Offset	Unique sequence number in partition
Producer	Sends messages
Consumer	Reads messages
Consumer Group	Logical group of consumers
Replication Factor	Copies of partition
Leader Partition	Handles read/write
Follower Partition	Backup
4. Topic & Partition Deep Understanding
Why Partitions Exist

Enables parallelism

Enables scalability

Enables fault tolerance

Example:

Topic: payments
Partition 0 → Consumer A
Partition 1 → Consumer B
Partition 2 → Consumer C

Ordering Guarantee

✅ Ordering is guaranteed only within a partition

❌ Not across partitions

Key-Based Routing
Producer(key="cust-101") → Always goes to same partition


Used to preserve order per business entity.

5. Producer Internals (How 메시age is sent)
Application
   ↓
Serializer
   ↓
Partitioner
   ↓
Batching
   ↓
Network Thread
   ↓
Kafka Broker (Disk)

Producer Acknowledgement (acks)
acks	Behaviour
0	No confirmation
1	Leader only
all	Leader + replicas (production safe)
Producer Reliability Options
acks=all
retries=5
enable.idempotence=true


These give exactly-once semantics at producer level.

6. Kafka Consumer Internals (Very Important)
Kafka Topic → Poll() → Deserialize → Process → Commit Offset

Offset Management
Type	Meaning
Auto Commit	Kafka commits automatically
Manual Commit	App controls commit
Delivery Semantics
Mode	Meaning
At Most Once	Possible data loss
At Least Once	Possible duplicates
Exactly Once	No loss, no duplicates (Kafka Streams + Transactions)
7. Consumer Groups & Parallelism (Interview Favorite)
Topic (3 Partitions)
P0 → Consumer-1
P1 → Consumer-2
P2 → Consumer-3


Rules:

1 partition → 1 consumer only

Consumers > partitions → some idle

Consumers < partitions → some consumers handle multiple partitions

Rebalancing Happens When:

New consumer joins

Consumer crashes

Topic partitions change

8. Kafka Storage & Retention

Kafka stores messages on disk, not memory.

Retention is based on:

Time

Size

log.retention.hours=168
log.retention.bytes=1073741824


Even if a consumer already read a message, Kafka does not delete it immediately.

9. Zookeeper vs KRaft (Modern Kafka)
Old Kafka	New Kafka
Uses Zookeeper	Uses KRaft
External dependency	Built-in consensus
Hard to manage	Simpler ops

Kafka 3+ → Moving to KRaft mode (no Zookeeper).

10. Spring Boot + Kafka Architecture (Your Project Type)
Postman
   ↓
REST Controller
   ↓
KafkaTemplate
   ↓
Kafka Broker
   ↓
@KafkaListener
   ↓
Business Logic

Producer Flow in Spring
Controller → Service → KafkaTemplate.send()

Consumer Flow in Spring
@KafkaListener → JsonDeserializer → DTO → Process

11. Serialization & Deserialization (Why Your Error Happened)

Kafka sends byte[] only.
So we must convert:

Java Object → JSON → Byte[]
Byte[] → JSON → Java Object


This is done by:

JsonSerializer

JsonDeserializer

Trusted packages are needed because:

Kafka protects against remote code execution attacks

You fixed it correctly by configuring trusted packages.

12. Kafka Delivery Guarantees (Advanced Interview Topic)
Feature	Used For
Idempotent Producer	Prevents duplicates
Transactions	Atomic multi-topic writes
Exactly Once Semantics	Financial systems

Used heavily in:

Payment systems

Banking

Order processing

13. Kafka vs RabbitMQ (Common Interview Comparison)
Kafka	RabbitMQ
Log-based	Queue-based
High throughput	Lower throughput
Retains messages	Deletes after consume
Pull-based	Push-based
Event streaming	Message queuing

Kafka = Stream Processing
RabbitMQ = Task Dispatching

14. Error Handling & Retry (Production Grade)

In real projects, you must implement:

Retry Topic → Dead Letter Topic (DLT)


Flow:

Main Topic → Retry Topic → DLT


Used when:

JSON failure

DB failure

Service downtime

15. Kafka Performance Tuning (Senior-Level Knowledge)

Producer:

linger.ms=5
batch.size=32768
compression.type=snappy


Consumer:

max.poll.records=500
fetch.min.bytes=1024


Broker:

num.network.threads=3
num.io.threads=8

16. Exactly Once Processing (Conceptual Flow)
Producer TX → Kafka TX → Kafka Streams → Consumer TX → DB Commit


Used in:

Financial transactions

Ledger systems

Inventory tracking

17. Real-World Microservice Kafka Pattern
Order Service → Order Topic → Payment Service
                            → Inventory Service
                            → Notification Service


This is called:

Event-Driven Architecture

Advantages:

Loose coupling

Async communication

High scalability

18. Common Kafka Interview Questions + Exact Answers
Q1. Can two consumers read the same partition?

✅ Yes, if they are in different consumer groups
❌ No, if they are in the same group

Q2. Is Kafka push or pull based?

✅ Pull-based

Q3. Where are offsets stored?

✅ In Kafka internal topic: __consumer_offsets

Q4. Can Kafka lose data?

✅ Only if:

acks=0

Replication factor = 1

Broker crash before flush

Q5. Does Kafka guarantee order?

✅ Yes, only within a partition

19. What You Already Successfully Implemented (Professional Summary)

You have now implemented:

✅ Kafka Producer in Spring Boot

✅ Kafka Consumer in Spring Boot

✅ JSON DTO Messaging

✅ Custom Serializer/Deserializer

✅ Consumer Groups

✅ Topic Management

✅ Offset Handling

✅ Postman → Kafka → Consumer verification

This is already mid-level to senior-level Kafka usage.

20. How You Should Explain Kafka in Interviews (Perfect 30-Second Answer)

“Apache Kafka is a distributed event-streaming platform used for high-throughput, fault-tolerant real-time data pipelines. It works on a topic-partition model where producers publish messages and consumers pull them using consumer groups. Ordering is guaranteed within a partition, offsets are managed by Kafka, and data is retained on disk for durability. In Spring Boot, we integrate it using KafkaTemplate for producers and @KafkaListener for consumers with JSON serialization and proper error handling.”
