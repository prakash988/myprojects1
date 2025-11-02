/**
 * Custom CarModel Dialog
 *
 * @author Vivek.gn
 * @since 17-09-2019
 */
Ext.define('PSAFS.view.customCarModelDialog.CustomCarModelDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsCustomCarModelDialog',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.carModelBody.CarModelBody',
		'PSAFS.i18n',
		'PSAFS.view.customCarModelDialog.CustomCarModelDialogController',
		'PSAFS.view.customCarModelDialog.CustomCarModelDialogViewModel'
	],

	viewModel: { type: 'psafsCustomCarModelDialogViewModel' },
	controller: 'psafsCustomCarModelDialogController',

	/**
	 * @event save
	 * Fires after the component is shown when calling the {@link Ext.Component#method-show show}
	 * method.
	 * @param {String} mode - item of BC.utils.BehaviorUtils.modes
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 * @since 1.1.0
	 */

	autoScroll: true,
	width: 1200,
	height: 500,
	closable: false,
	//constrain: true,
	modal: true,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	bbar: [
		'->',
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancel'
		})
	],

	/**
	 * @param {String} mode - item of {@link BC.utils.BehaviorUtils.modes}
	 * @param {String} customerContractConditionCarModelId
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {String | null} [customerContractId]
	 * @param {String | null} [customerContractPeriodId]
	 * @param {String | null} [customerContractConditionId]
	 */
	initDialog: function (mode, customerContractConditionCarModelId, carModelOTO, customerContractId, customerContractPeriodId, customerContractConditionId) {
		var vm = this.getViewModel();

		vm.set('customCarModelDialogMode', mode);
		this.show();
		this.setTitle(PSAFS.i18n.text.MODELLGRUPPE_BEARBEITEN);

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			this.setTitle(PSAFS.i18n.text.MODELLGRUPPE_ANLEGEN);
			this.lookupController().readCarModelData(null, customerContractId, customerContractPeriodId, customerContractConditionId);
		} else if (carModelOTO) {
			this.down('psafsCarModelBody').setCarModelDetail(carModelOTO)
		} else {
			this.lookupController().readCarModelData(customerContractConditionCarModelId, customerContractId, customerContractPeriodId, null);
		}
	},
	items: [
		{
			xtype: 'psafsCarModelBody',
			reference: 'customCarModelBody',
			width: 1178,
			bind: {
				mode: '{customCarModelDialogMode}'
			}
		}]
});
