create table postings (
    id bigint generated always as identity primary key,
    posting_key text UNIQUE,
    sig text not null,
    source text,
    company text,
    title text,
    url text,
    location text,
    deadline date,
    first_seen date,
    first_reported date,
    fit_score int,
    status text not null default '미작성',
    status_by text,
    status_at text,
    note text
);

create index idx_sig on postings(sig);
create table reminder_log
(
    id        bigint generated always as identity primary key,
    sig       text not null,
    threshold int  not null,
    sent_at   timestamp,

    constraint uq_sig_threshold unique (sig, threshold)
);
create index idx_url on postings(url);
create table analysis (
    id        bigint generated always as identity primary key,
    analysis_key text unique,
    sig text,
    content_hash text not null,
    criteria_hash text not null,
    analyzed_at date not null,
    result date not null,
    snapshot text
);