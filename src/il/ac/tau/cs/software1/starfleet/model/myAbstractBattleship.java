package il.ac.tau.cs.software1.starfleet.model;
import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    private List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon() {
        return weapons;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = super.getFirePower();
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }

    protected int getWeaponsMaintenanceCost() {
        int totalMaintenanceCost = 0;
        for (Weapon weapon : weapons) {
            totalMaintenanceCost += weapon.getAnnualMaintenanceCost();
        }
        return totalMaintenanceCost;
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + weapons;
    }
}
