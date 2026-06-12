CREATE KEYSPACE IF NOT EXISTS whatsapp_clone
WITH replication = {
    'class': 'NetworkTopologyStrategy',
    'datacenter1': 1
};

CREATE TABLE IF NOT EXISTS whatsapp_clone.users (
    user_id text PRIMARY KEY,
    name text,
    profile_picture_url text,
    created_at timestamp
);

ALTER TABLE whatsapp_clone.users ADD IF NOT EXISTS name text;
