package marcel.demonworld.armygenerator.controllers;


import marcel.demonworld.armygenerator.dto.game.EntityDTOs.*;
import marcel.demonworld.armygenerator.dto.game.WrapperDTOs.FactionDataDTO;
import marcel.demonworld.armygenerator.mappingInterfaces.UnitCardToFactionDataMapper;
import marcel.demonworld.armygenerator.services.game.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/public/game")
public class ArmyController {

    @Autowired
    private UnitCardService armyService;

    @Autowired
    private AllyAndAlternativesService allyService;

    @Autowired
    private FactionService factionService;

    @Autowired
    private SecondSubFactionService secondSubFactionService;

    @Autowired
    private UnitCardToFactionDataMapper unitCardToFactionDataMapper;

    @Autowired
    private FactionColorService factionColorService;

    /**
     * Returns ALL unit cards currently in the game, as an unordered, unfiltered list.
     *
     * @return all unit cards in the game
     */
    @GetMapping("/allUnits")
    public List<UnitCardDTO> getAllUnitCards() {
        return armyService.findAllUnitDTOs();
    }

    /**
     * Returns all unitCards in the game as a list of factionDTOs.
     * Every DTO contains the name of the faction, a list of its units and a list of its sub factions.
     *
     * @return all factions as a list of factionDTO.
     */
    @GetMapping("/factionDTOs")
    public List<FactionDataDTO> getAllFactionDTOs() {

        List<UnitCardDTO> unitCards = armyService.findAllUnitDTOs();
        List<AllianceAndAlternativesDTO> allAllianceAndAlternativeDTOS = allyService.returnAll();
        List<SecondSubFactionDTO> allSecondSubFactions = secondSubFactionService.returnAll();
        List<FactionColorDTO> allFactionColors = factionColorService.returnAll();

        return unitCardToFactionDataMapper.unitCardToFactionData(unitCards, allAllianceAndAlternativeDTOS, allSecondSubFactions);
    }

    /**
     * Returns all faction names in the game. The names are returned as a simple String array.
     *
     * @return all faction names as a String array.
     */
    @GetMapping("/factionNames")
    public List<String> getAllFactionNames() {
        return factionService.returnAll().stream().map(FactionDTO::getFactionName).collect(Collectors.toList());
    }

    /**
     * Returns the stored color for the faction.
     *
     * @return the stored color as a list of three values.
     */
    @GetMapping("/factionColors")
    public List<FactionColorDTO> getAllFactionColors() {
        return factionColorService.returnAll();
    }

    /**
     * Returns the most common unit type for the passed faction and subfaction.
     *
     * @return A String that represents the unit type.
     */
    @GetMapping("/mostCommonUnitType")
    public String getMostCommonUnitType(@RequestParam String faction, @RequestParam String subFaction) {
        return factionService.returnMostCommonUnitType(faction, subFaction);
    }


}