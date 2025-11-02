/**
 *
 * @author petr.darbujan
 * @since 15.02.2018
 */
Ext.define('PSAFS.view.customer.NewCustomerWizardViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsNewCustomerWizardViewModel',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	uses: [
		'PSAFS.i18n'
	],

	stores: {},

	formulas: {
		isBtnPreviousHidden: {
			bind: '{activeTabIndex}',
			get: function (activeTabIndex) {
				return activeTabIndex < 1;
			}
		},

		isBtnNextHidden: function (get) {
			var activeTabIndex = get('activeTabIndex'),
				isContractCreation = get('isContractCreation');
			return (isContractCreation) ? (activeTabIndex === 4) : (activeTabIndex === 3);
		},

		isBtnNextDisabled: function (get) {
			var activeTabIndex = get('activeTabIndex'),
				isContractCreation = get('isContractCreation');
			return (isContractCreation) ? (activeTabIndex === 4) : (activeTabIndex === 3);
		},

		wizardTitle: function (get) {
			var stepNumber = get('activeTabIndex') + 1,
				totalSteps = get('totalSteps');

			return (stepNumber < 1)
				? ' -.-'
				: PSAFS.i18n.text.common.dlg.title.STEP + ' ' + stepNumber + ' ' + PSAFS.i18n.text.common.field.label.FROM + ' ' + totalSteps + ': ' + this.getView().getSlaveTabPanel().activeTab.title;
		},

		totalSteps: {
			bind: '{isContractCreation}',
			get: function (isContractCreation) {
				return (isContractCreation) ? 5 : 4;
			}
		}

		// wizardPermissions: {
		// 	bind: '{isContractCreation}',
		// 	get: function (isContractCreation) {
		// 		return {
		// 			step1: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
		// 			step2: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
		// 			step3: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
		// 			step4: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
		// 			step5: (isContractCreation) ? BC.utils.BehaviorUtils.behaviors.ENABLED.name : BC.utils.BehaviorUtils.behaviors.HIDDEN.name
		// 		}
		// 	}
		// }

	},

	/**
	 * @returns {PSAFS.customer.CustomerWizardOTO}
	 */
	getWizardData: function(){
	return this.get('wizardData');
	},

	data: {
		isContractCreation: false,

		//PRIVATE -----------------------------------------------------------------------------------------------------------------------

		wizardData: null,
		wizardTitle: undefined,
		wizardPermissions: null,
		workflowData: null,

		newCustomerWizardMode: BC.utils.BehaviorUtils.modes.create,

		activeTabIndex: -1,

		activeStep: undefined
	}
});