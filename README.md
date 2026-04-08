# Spring AI Caching Example

Simple Example of Using Spring AI and Redis Cache

## Context

Leveraging Spring Cache to support token consumption reduction for simple statements.

Combines Spring AI and working with cloud-based inference (e.g. Mistral) and Spring Cache (Redis).

Goal is to reduce token usage for "known" prompts from the user.  For example "Hi".  
