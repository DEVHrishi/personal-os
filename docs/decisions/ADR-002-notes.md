
# ADR-002: Minimal Notes Module

- Status: Accepted
- Date: 2026-12-13

## Context

The existing Notion Notes page is primarily used for
capturing temporary information.

The user does not require a sophisticated knowledge
management system.

The objective is to reproduce the essential capture
workflow with minimal complexity.

## Decision

Implement Notes as a collection of independent
plain-text records.

Each record supports:

- Create
- Read
- Update
- Delete
- Content search

The module will not have titles, categories, tags,
rich-text formatting, pinning or archiving.

## Data Model

Use a single PostgreSQL table named `notes`.

Fields:

- id
- user_id
- content
- created_at
- updated_at

## API

Expose REST endpoints under:

/api/v1/notes

## Alternatives Considered

### Alternative 1: Notion-like Knowledge Base

Features could include nested pages, rich-text editing,
tags, categories and interconnected notes.

Rejected because these features do not address the
current requirement.

### Alternative 2: Single Running Scratchpad

All captured information would be stored in one
continuously edited document.

Rejected because independent notes provide easier
editing, retrieval and deletion.

### Alternative 3: Independent Plain-text Notes

Each capture is stored as an independent record.

Selected.

## Consequences

Positive:

- Simple user experience.
- Minimal database model.
- Straightforward API.
- Easy to test and maintain.
- No unnecessary organizational overhead.

Trade-offs:

- No advanced organization.
- No rich-text formatting.
- No version history.
- No hierarchical relationships.

These limitations are intentional.

## Superseded Decisions

The earlier proposal for Inbox, Reference and Ideas
categories, tags, Markdown editing, pinning and
archiving is superseded by this decision.

## Future Considerations

Additional functionality may be considered only when
a demonstrated usage requirement emerges.
