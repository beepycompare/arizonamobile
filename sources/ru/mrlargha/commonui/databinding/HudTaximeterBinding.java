package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class HudTaximeterBinding implements ViewBinding {
    public final HudCounterAccumulatedEnergyBinding accumulatedEnergy;
    public final HudCounterBaseJumpingBinding baseJumping;
    public final HudCounterBimoBinding bimoCounter;
    public final HudCounterBrokingIceBinding brokingIce;
    public final HudCounterBusConditionBinding busCondition;
    public final HudCounterCharityCoverageBinding charityCoverage;
    public final HudCounterChaseBinding chaseCounter;
    public final HudCounterCombineConditionBinding combineCondition;
    public final HudCounterConditionPackageBinding conditionPackage;
    public final HudCounterConditionSledBinding conditionSled;
    public final HudCounterBinding counter;
    public final HudCounterDamageAssessmentBinding damageAssessment;
    public final HudCounterDeliveryGiftsBinding deliveryGifts;
    public final HudCounterDistanceToHomeBinding distanceToHome;
    public final HudCounterDoorBinding doorCounter;
    public final HudCounterEpidemicZoneBinding epidemicZone;
    public final HudCounterEscapeBinding escape;
    public final HudCounterFirefighterParticipantsBinding firefighter;
    public final HudCounterFranclinSteinBinding franclinStein;
    public final HudCounterGhostRiftBinding ghostRift;
    public final HudCounterGhostsBinding ghosts;
    public final HudCounterHalloweenCoinsBinding halloweenCoins;
    public final HudTaximeterStopwatchBinding hudTaximeterArmySecond;
    public final HudTaximeterContainerBinding hudTaximeterLayoutContainer;
    public final HudCounterKilledZombiesBinding killedZombies;
    public final HudCounterKrampBinding krampCounter;
    public final HudCounterLordRingsBinding lordRigns;
    public final HudCounterLuminaBinding luminaCounter;
    public final HudCounterNewYearBinding newYearTaxi;
    public final HudCounterNoiseLevelBinding noiseLevel;
    public final HudCounterPlagueShipBinding plagueShip;
    public final HudCounterPlagueZoneBinding plagueZone;
    public final HudCounterRacePositionBinding racePosition;
    public final HudCounterRollingSnowballBinding rollingSnowball;
    private final FrameLayout rootView;
    public final HudCounterSantaCarBinding santaCar;
    public final HudCounterSearchCrystalsBinding searchCrystal;
    public final HudCounterShootingGalleryBinding shootingGallery;
    public final HudCounterStationsBinding stationsCounter;
    public final HudSupplyBinding supply;
    public final HudCounterTeamScoreBinding teamScore;
    public final HudCounterTofuCoolingBinding tofuCooling;
    public final HudCounterVictorBinding victorCounter;
    public final HudCounterWerewolfRoleBinding werewolfRole;
    public final HudCounterZombieModeBinding zombieMode;

    private HudTaximeterBinding(FrameLayout rootView, HudCounterAccumulatedEnergyBinding accumulatedEnergy, HudCounterBaseJumpingBinding baseJumping, HudCounterBimoBinding bimoCounter, HudCounterBrokingIceBinding brokingIce, HudCounterBusConditionBinding busCondition, HudCounterCharityCoverageBinding charityCoverage, HudCounterChaseBinding chaseCounter, HudCounterCombineConditionBinding combineCondition, HudCounterConditionPackageBinding conditionPackage, HudCounterConditionSledBinding conditionSled, HudCounterBinding counter, HudCounterDamageAssessmentBinding damageAssessment, HudCounterDeliveryGiftsBinding deliveryGifts, HudCounterDistanceToHomeBinding distanceToHome, HudCounterDoorBinding doorCounter, HudCounterEpidemicZoneBinding epidemicZone, HudCounterEscapeBinding escape, HudCounterFirefighterParticipantsBinding firefighter, HudCounterFranclinSteinBinding franclinStein, HudCounterGhostRiftBinding ghostRift, HudCounterGhostsBinding ghosts, HudCounterHalloweenCoinsBinding halloweenCoins, HudTaximeterStopwatchBinding hudTaximeterArmySecond, HudTaximeterContainerBinding hudTaximeterLayoutContainer, HudCounterKilledZombiesBinding killedZombies, HudCounterKrampBinding krampCounter, HudCounterLordRingsBinding lordRigns, HudCounterLuminaBinding luminaCounter, HudCounterNewYearBinding newYearTaxi, HudCounterNoiseLevelBinding noiseLevel, HudCounterPlagueShipBinding plagueShip, HudCounterPlagueZoneBinding plagueZone, HudCounterRacePositionBinding racePosition, HudCounterRollingSnowballBinding rollingSnowball, HudCounterSantaCarBinding santaCar, HudCounterSearchCrystalsBinding searchCrystal, HudCounterShootingGalleryBinding shootingGallery, HudCounterStationsBinding stationsCounter, HudSupplyBinding supply, HudCounterTeamScoreBinding teamScore, HudCounterTofuCoolingBinding tofuCooling, HudCounterVictorBinding victorCounter, HudCounterWerewolfRoleBinding werewolfRole, HudCounterZombieModeBinding zombieMode) {
        this.rootView = rootView;
        this.accumulatedEnergy = accumulatedEnergy;
        this.baseJumping = baseJumping;
        this.bimoCounter = bimoCounter;
        this.brokingIce = brokingIce;
        this.busCondition = busCondition;
        this.charityCoverage = charityCoverage;
        this.chaseCounter = chaseCounter;
        this.combineCondition = combineCondition;
        this.conditionPackage = conditionPackage;
        this.conditionSled = conditionSled;
        this.counter = counter;
        this.damageAssessment = damageAssessment;
        this.deliveryGifts = deliveryGifts;
        this.distanceToHome = distanceToHome;
        this.doorCounter = doorCounter;
        this.epidemicZone = epidemicZone;
        this.escape = escape;
        this.firefighter = firefighter;
        this.franclinStein = franclinStein;
        this.ghostRift = ghostRift;
        this.ghosts = ghosts;
        this.halloweenCoins = halloweenCoins;
        this.hudTaximeterArmySecond = hudTaximeterArmySecond;
        this.hudTaximeterLayoutContainer = hudTaximeterLayoutContainer;
        this.killedZombies = killedZombies;
        this.krampCounter = krampCounter;
        this.lordRigns = lordRigns;
        this.luminaCounter = luminaCounter;
        this.newYearTaxi = newYearTaxi;
        this.noiseLevel = noiseLevel;
        this.plagueShip = plagueShip;
        this.plagueZone = plagueZone;
        this.racePosition = racePosition;
        this.rollingSnowball = rollingSnowball;
        this.santaCar = santaCar;
        this.searchCrystal = searchCrystal;
        this.shootingGallery = shootingGallery;
        this.stationsCounter = stationsCounter;
        this.supply = supply;
        this.teamScore = teamScore;
        this.tofuCooling = tofuCooling;
        this.victorCounter = victorCounter;
        this.werewolfRole = werewolfRole;
        this.zombieMode = zombieMode;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudTaximeterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudTaximeterBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_taximeter, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudTaximeterBinding bind(View rootView) {
        int i = R.id.accumulated_energy;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            HudCounterAccumulatedEnergyBinding bind = HudCounterAccumulatedEnergyBinding.bind(findChildViewById);
            i = R.id.base_jumping;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (findChildViewById2 != null) {
                HudCounterBaseJumpingBinding bind2 = HudCounterBaseJumpingBinding.bind(findChildViewById2);
                i = R.id.bimo_counter;
                View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (findChildViewById3 != null) {
                    HudCounterBimoBinding bind3 = HudCounterBimoBinding.bind(findChildViewById3);
                    i = R.id.broking_ice;
                    View findChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                    if (findChildViewById4 != null) {
                        HudCounterBrokingIceBinding bind4 = HudCounterBrokingIceBinding.bind(findChildViewById4);
                        i = R.id.bus_condition;
                        View findChildViewById5 = ViewBindings.findChildViewById(rootView, i);
                        if (findChildViewById5 != null) {
                            HudCounterBusConditionBinding bind5 = HudCounterBusConditionBinding.bind(findChildViewById5);
                            i = R.id.charity_coverage;
                            View findChildViewById6 = ViewBindings.findChildViewById(rootView, i);
                            if (findChildViewById6 != null) {
                                HudCounterCharityCoverageBinding bind6 = HudCounterCharityCoverageBinding.bind(findChildViewById6);
                                i = R.id.chase_counter;
                                View findChildViewById7 = ViewBindings.findChildViewById(rootView, i);
                                if (findChildViewById7 != null) {
                                    HudCounterChaseBinding bind7 = HudCounterChaseBinding.bind(findChildViewById7);
                                    i = R.id.combine_condition;
                                    View findChildViewById8 = ViewBindings.findChildViewById(rootView, i);
                                    if (findChildViewById8 != null) {
                                        HudCounterCombineConditionBinding bind8 = HudCounterCombineConditionBinding.bind(findChildViewById8);
                                        i = R.id.condition_package;
                                        View findChildViewById9 = ViewBindings.findChildViewById(rootView, i);
                                        if (findChildViewById9 != null) {
                                            HudCounterConditionPackageBinding bind9 = HudCounterConditionPackageBinding.bind(findChildViewById9);
                                            i = R.id.condition_sled;
                                            View findChildViewById10 = ViewBindings.findChildViewById(rootView, i);
                                            if (findChildViewById10 != null) {
                                                HudCounterConditionSledBinding bind10 = HudCounterConditionSledBinding.bind(findChildViewById10);
                                                i = R.id.counter;
                                                View findChildViewById11 = ViewBindings.findChildViewById(rootView, i);
                                                if (findChildViewById11 != null) {
                                                    HudCounterBinding bind11 = HudCounterBinding.bind(findChildViewById11);
                                                    i = R.id.damage_assessment;
                                                    View findChildViewById12 = ViewBindings.findChildViewById(rootView, i);
                                                    if (findChildViewById12 != null) {
                                                        HudCounterDamageAssessmentBinding bind12 = HudCounterDamageAssessmentBinding.bind(findChildViewById12);
                                                        i = R.id.delivery_gifts;
                                                        View findChildViewById13 = ViewBindings.findChildViewById(rootView, i);
                                                        if (findChildViewById13 != null) {
                                                            HudCounterDeliveryGiftsBinding bind13 = HudCounterDeliveryGiftsBinding.bind(findChildViewById13);
                                                            i = R.id.distance_to_home;
                                                            View findChildViewById14 = ViewBindings.findChildViewById(rootView, i);
                                                            if (findChildViewById14 != null) {
                                                                HudCounterDistanceToHomeBinding bind14 = HudCounterDistanceToHomeBinding.bind(findChildViewById14);
                                                                i = R.id.door_counter;
                                                                View findChildViewById15 = ViewBindings.findChildViewById(rootView, i);
                                                                if (findChildViewById15 != null) {
                                                                    HudCounterDoorBinding bind15 = HudCounterDoorBinding.bind(findChildViewById15);
                                                                    i = R.id.epidemic_zone;
                                                                    View findChildViewById16 = ViewBindings.findChildViewById(rootView, i);
                                                                    if (findChildViewById16 != null) {
                                                                        HudCounterEpidemicZoneBinding bind16 = HudCounterEpidemicZoneBinding.bind(findChildViewById16);
                                                                        i = R.id.escape;
                                                                        View findChildViewById17 = ViewBindings.findChildViewById(rootView, i);
                                                                        if (findChildViewById17 != null) {
                                                                            HudCounterEscapeBinding bind17 = HudCounterEscapeBinding.bind(findChildViewById17);
                                                                            i = R.id.firefighter;
                                                                            View findChildViewById18 = ViewBindings.findChildViewById(rootView, i);
                                                                            if (findChildViewById18 != null) {
                                                                                HudCounterFirefighterParticipantsBinding bind18 = HudCounterFirefighterParticipantsBinding.bind(findChildViewById18);
                                                                                i = R.id.franclin_stein;
                                                                                View findChildViewById19 = ViewBindings.findChildViewById(rootView, i);
                                                                                if (findChildViewById19 != null) {
                                                                                    HudCounterFranclinSteinBinding bind19 = HudCounterFranclinSteinBinding.bind(findChildViewById19);
                                                                                    i = R.id.ghost_rift;
                                                                                    View findChildViewById20 = ViewBindings.findChildViewById(rootView, i);
                                                                                    if (findChildViewById20 != null) {
                                                                                        HudCounterGhostRiftBinding bind20 = HudCounterGhostRiftBinding.bind(findChildViewById20);
                                                                                        i = R.id.ghosts;
                                                                                        View findChildViewById21 = ViewBindings.findChildViewById(rootView, i);
                                                                                        if (findChildViewById21 != null) {
                                                                                            HudCounterGhostsBinding bind21 = HudCounterGhostsBinding.bind(findChildViewById21);
                                                                                            i = R.id.halloween_coins;
                                                                                            View findChildViewById22 = ViewBindings.findChildViewById(rootView, i);
                                                                                            if (findChildViewById22 != null) {
                                                                                                HudCounterHalloweenCoinsBinding bind22 = HudCounterHalloweenCoinsBinding.bind(findChildViewById22);
                                                                                                i = R.id.hud_taximeter_army_second;
                                                                                                View findChildViewById23 = ViewBindings.findChildViewById(rootView, i);
                                                                                                if (findChildViewById23 != null) {
                                                                                                    HudTaximeterStopwatchBinding bind23 = HudTaximeterStopwatchBinding.bind(findChildViewById23);
                                                                                                    i = R.id.hud_taximeter_layout_container;
                                                                                                    View findChildViewById24 = ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (findChildViewById24 != null) {
                                                                                                        HudTaximeterContainerBinding bind24 = HudTaximeterContainerBinding.bind(findChildViewById24);
                                                                                                        i = R.id.killed_zombies;
                                                                                                        View findChildViewById25 = ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (findChildViewById25 != null) {
                                                                                                            HudCounterKilledZombiesBinding bind25 = HudCounterKilledZombiesBinding.bind(findChildViewById25);
                                                                                                            i = R.id.kramp_counter;
                                                                                                            View findChildViewById26 = ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (findChildViewById26 != null) {
                                                                                                                HudCounterKrampBinding bind26 = HudCounterKrampBinding.bind(findChildViewById26);
                                                                                                                i = R.id.lord_rigns;
                                                                                                                View findChildViewById27 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (findChildViewById27 != null) {
                                                                                                                    HudCounterLordRingsBinding bind27 = HudCounterLordRingsBinding.bind(findChildViewById27);
                                                                                                                    i = R.id.lumina_counter;
                                                                                                                    View findChildViewById28 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (findChildViewById28 != null) {
                                                                                                                        HudCounterLuminaBinding bind28 = HudCounterLuminaBinding.bind(findChildViewById28);
                                                                                                                        i = R.id.new_year_taxi;
                                                                                                                        View findChildViewById29 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (findChildViewById29 != null) {
                                                                                                                            HudCounterNewYearBinding bind29 = HudCounterNewYearBinding.bind(findChildViewById29);
                                                                                                                            i = R.id.noise_level;
                                                                                                                            View findChildViewById30 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (findChildViewById30 != null) {
                                                                                                                                HudCounterNoiseLevelBinding bind30 = HudCounterNoiseLevelBinding.bind(findChildViewById30);
                                                                                                                                i = R.id.plague_ship;
                                                                                                                                View findChildViewById31 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                if (findChildViewById31 != null) {
                                                                                                                                    HudCounterPlagueShipBinding bind31 = HudCounterPlagueShipBinding.bind(findChildViewById31);
                                                                                                                                    i = R.id.plague_zone;
                                                                                                                                    View findChildViewById32 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                    if (findChildViewById32 != null) {
                                                                                                                                        HudCounterPlagueZoneBinding bind32 = HudCounterPlagueZoneBinding.bind(findChildViewById32);
                                                                                                                                        i = R.id.race_position;
                                                                                                                                        View findChildViewById33 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                        if (findChildViewById33 != null) {
                                                                                                                                            HudCounterRacePositionBinding bind33 = HudCounterRacePositionBinding.bind(findChildViewById33);
                                                                                                                                            i = R.id.rolling_snowball;
                                                                                                                                            View findChildViewById34 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                            if (findChildViewById34 != null) {
                                                                                                                                                HudCounterRollingSnowballBinding bind34 = HudCounterRollingSnowballBinding.bind(findChildViewById34);
                                                                                                                                                i = R.id.santa_car;
                                                                                                                                                View findChildViewById35 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                if (findChildViewById35 != null) {
                                                                                                                                                    HudCounterSantaCarBinding bind35 = HudCounterSantaCarBinding.bind(findChildViewById35);
                                                                                                                                                    i = R.id.search_crystal;
                                                                                                                                                    View findChildViewById36 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                    if (findChildViewById36 != null) {
                                                                                                                                                        HudCounterSearchCrystalsBinding bind36 = HudCounterSearchCrystalsBinding.bind(findChildViewById36);
                                                                                                                                                        i = R.id.shooting_gallery;
                                                                                                                                                        View findChildViewById37 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                        if (findChildViewById37 != null) {
                                                                                                                                                            HudCounterShootingGalleryBinding bind37 = HudCounterShootingGalleryBinding.bind(findChildViewById37);
                                                                                                                                                            i = R.id.stations_counter;
                                                                                                                                                            View findChildViewById38 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                            if (findChildViewById38 != null) {
                                                                                                                                                                HudCounterStationsBinding bind38 = HudCounterStationsBinding.bind(findChildViewById38);
                                                                                                                                                                i = R.id.supply;
                                                                                                                                                                View findChildViewById39 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                if (findChildViewById39 != null) {
                                                                                                                                                                    HudSupplyBinding bind39 = HudSupplyBinding.bind(findChildViewById39);
                                                                                                                                                                    i = R.id.team_score;
                                                                                                                                                                    View findChildViewById40 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                    if (findChildViewById40 != null) {
                                                                                                                                                                        HudCounterTeamScoreBinding bind40 = HudCounterTeamScoreBinding.bind(findChildViewById40);
                                                                                                                                                                        i = R.id.tofu_cooling;
                                                                                                                                                                        View findChildViewById41 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                        if (findChildViewById41 != null) {
                                                                                                                                                                            HudCounterTofuCoolingBinding bind41 = HudCounterTofuCoolingBinding.bind(findChildViewById41);
                                                                                                                                                                            i = R.id.victor_counter;
                                                                                                                                                                            View findChildViewById42 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                            if (findChildViewById42 != null) {
                                                                                                                                                                                HudCounterVictorBinding bind42 = HudCounterVictorBinding.bind(findChildViewById42);
                                                                                                                                                                                i = R.id.werewolf_role;
                                                                                                                                                                                View findChildViewById43 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                if (findChildViewById43 != null) {
                                                                                                                                                                                    HudCounterWerewolfRoleBinding bind43 = HudCounterWerewolfRoleBinding.bind(findChildViewById43);
                                                                                                                                                                                    i = R.id.zombie_mode;
                                                                                                                                                                                    View findChildViewById44 = ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                    if (findChildViewById44 != null) {
                                                                                                                                                                                        return new HudTaximeterBinding((FrameLayout) rootView, bind, bind2, bind3, bind4, bind5, bind6, bind7, bind8, bind9, bind10, bind11, bind12, bind13, bind14, bind15, bind16, bind17, bind18, bind19, bind20, bind21, bind22, bind23, bind24, bind25, bind26, bind27, bind28, bind29, bind30, bind31, bind32, bind33, bind34, bind35, bind36, bind37, bind38, bind39, bind40, bind41, bind42, bind43, HudCounterZombieModeBinding.bind(findChildViewById44));
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
