package marcel.demonworld.armygenerator.repositories.game;


import marcel.demonworld.armygenerator.entities.game.Faction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FactionRepository extends JpaRepository<Faction, Integer> {

    @Query(value = "Select unittype from units where" +
            " subfaction = :subFaction and faction = :faction " +
            "group by unitType order by count(unittype) DESC Limit 1", nativeQuery = true)
    String findMostCommonUnitType(@Param("faction") String faction, @Param("subFaction") String subFaction);

}
