//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // interface = a template that can be applied to a class.
    // similar to inheritance, but specifies what a class has/must do
    // classes can apply to more than one interface, inheritance is limited to 1 super

    Rabbit rabbit = new Rabbit();
    rabbit.flee();

    Hawk hawk = new Hawk();
    hawk.hunt();

    Fish fish = new Fish();
    fish.hunt();
    fish.flee();
}
