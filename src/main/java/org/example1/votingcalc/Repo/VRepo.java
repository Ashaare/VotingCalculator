package org.example1.votingcalc.Repo;

import org.example1.votingcalc.entity.VEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VRepo extends JpaRepository <VEntity,Integer> {
}
