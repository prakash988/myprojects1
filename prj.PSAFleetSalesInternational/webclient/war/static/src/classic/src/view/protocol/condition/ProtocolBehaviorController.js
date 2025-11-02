/**
 * Protocol Behavior Controller
 *
 * @author Vivek.gn
 * @since 23-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBehaviorController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsProtocolBehaviorController',

    onRefresh: function(){
    },

    onCarCountRequiredChange: function(checkbox, newValue) {
        const me = this,
            vm = me.getView(),
            protocolBehaviorValue = vm.getValue();

        if(protocolBehaviorValue) {
            protocolBehaviorValue.carCountRequired = newValue;
            vm.publishState('value', protocolBehaviorValue);
        }
    },

    onImportedCarModelSupportedChange: function(checkbox, newValue) {
        const me = this,
            vm = me.getView(),
            protocolBehaviorValue = vm.getValue();

        protocolBehaviorValue.importedCarModelSupported = newValue;
        vm.publishState('value', protocolBehaviorValue);
    },

    onCustomCarModelSupportedChange: function(checkbox, newValue) {
        const me = this,
            vm = me.getView(),
            protocolBehaviorValue = vm.getValue();

        protocolBehaviorValue.customCarModelSupported = newValue;
        vm.publishState('value', protocolBehaviorValue);
    },

    onCarModelSetTypeChange: function(checkbox, newValue) {
        const me = this,
            vm = me.getView(),
            protocolBehaviorValue = vm.getValue();

        protocolBehaviorValue.carModelSetType = newValue;
        vm.publishState('value', protocolBehaviorValue);
    },

    onProtocolCreationStrategyChange: function(checkbox, newValue) {
        const me = this,
            vm = me.getView(),
            protocolBehaviorValue = vm.getValue();

        protocolBehaviorValue.protocolCreationStrategy = newValue;
        vm.publishState('value', protocolBehaviorValue);
    },

    onProtocolCarModelSetTypeChange: function (btn, newValue) {
        const checkboxGroup = btn.up('fieldset').getComponent('checkboxGroupContainer');

        checkboxGroup.setAllowBlank(!newValue);
        checkboxGroup.validate();
    },
});