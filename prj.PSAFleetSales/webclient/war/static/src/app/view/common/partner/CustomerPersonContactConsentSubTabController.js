/**
 * CustomerPersonContactConsentSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonContactConsentSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPersonContactConsentSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata'
	],

	onRender: function () {
		var vm = this.getViewModel();

		this.onRefresh(function () {
			// Link to the data invoking all necessary bindings
			vm.linkTo('dialogRecord', '{dialogRecord}');
		});

	},

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			mode = vm.get('dialogMode'),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			consentToPersonalDataProcessingTypeId = Ext.isObject(dialogRecord.consentToPersonalDataProcessingType) ?
				dialogRecord.consentToPersonalDataProcessingType.id : dialogRecord.consentToPersonalDataProcessingType,
			stopModeBehavior;

		if (mode === BC.utils.BehaviorUtils.modes.create || consentToPersonalDataProcessingTypeId === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name) {
			stopModeBehavior = BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
		}
		else {
			stopModeBehavior = BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		}

		vm.set('stopModeBehavior', stopModeBehavior);
		vm.notify();
	}
});