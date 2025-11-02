/**
 * CustomerPersonOtherPersonalDataSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPersonOtherPersonalDataSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel'
	],

	onSubTabActivate: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord');


		if (dialogRecord.isActive && dialogRecord.isMain) {
			vm.set('isActiveModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		} else {
			vm.set('isActiveModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		}


		if (Ext.isEmpty(dialogRecord.email)) {
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		} else {
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}

		if (dialogRecord.isActive && dialogRecord.isMain) {
			vm.set('isActiveModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		} else {
			vm.set('isActiveModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		}

		vm.set('emailOriginalValue', dialogRecord.email);
		vm.getStore('emailSupportTypeStore').loadRawData(dialogRecord.availableEmailSupportTypeList);
		vm.notify();
	},

	onIsActiveChange: function (c, newValue) {
		var me = this,
			vm = me.getViewModel();

		if (newValue && !vm.get('dialogRecord.isMain')) {
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		} else {
			vm.set('dialogRecord.' + PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.isMain.name, newValue);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
		vm.notify();
	},


	onEmailChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			emailSupportTypeCmp = v.lookupReference('emailSupportTypeCmp'),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			emailSupportTypeList = dialogRecord.availableEmailSupportTypeList;

		if (c.isValid() && !Ext.isEmpty(newVal)) {
			emailSupportTypeCmp.setValue(emailSupportTypeList[0]);
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		} else {
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}
	}
});