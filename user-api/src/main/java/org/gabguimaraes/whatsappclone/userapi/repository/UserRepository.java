package org.gabguimaraes.whatsappclone.userapi.repository;

import org.gabguimaraes.whatsappclone.userapi.model.User;
import org.springframework.data.cassandra.repository.CassandraRepository;

public interface UserRepository extends CassandraRepository<User, String> {
}
