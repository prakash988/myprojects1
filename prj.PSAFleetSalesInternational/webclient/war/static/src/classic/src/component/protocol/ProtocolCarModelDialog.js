/**
 * Protocol CarModel Dialog
 *
 * @author Vivek.gn
 * @since 09-11-2020
 */
Ext.define('PSAFS.component.protocol.ProtocolCarModelDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsProtocolCarModelDialog',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.carModelBody.CarModelBody',
		'PSAFS.component.protocol.ProtocolCarModelDialogController',
		'PSAFS.component.protocol.ProtocolCarModelDialogViewModel',
		'PSAFS.i18n'
	],

	viewModel: { type: 'psafsProtocolCarModelDialogViewModel' },
	controller: 'psafsProtocolCarModelDialogController',

	/**
	 * @event save
	 * Fires after the component is shown when calling the {@link Ext.Component#method-show show}
	 * method.
	 * @param {String} mode - item of BC.utils.BehaviorUtils.modes
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 * @param {Ext.data.Model} protocol car model record
	 * @since 1.1.0
	 */

	/**
	 * @event cancelModification
	 * Fires when the dialog is closed without saving
	 * @param {Ext.data.Model} protocol car model record
	 */

	autoScroll: true,
	width: 1200,
	height: 560,
	closable: false,
	modal: true,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	renderTo: Ext.getBody(),

	bind: {
		mode: '{tabMode}',
		title: '{dialogTitle}'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancel'
		}),
		PSAFS.component.Button.createButtonClose({
			handler: 'onClose'
		})
	],


	/**
	 *
	 * @param {String} mode - item of {@link BC.utils.BehaviorUtils.modes}
	 * @param {Object}  params
	 * @param {String}  url
	 * @param {Ext.data.Model} record
	 * @param protocolControllerName controller name
	 */
	initDialog: function (mode, params, record, protocolControllerName) {
		const vm = this.getViewModel();

		vm.set('customCarModelDialogMode', mode);
		vm.set('tabMode', mode);
		vm.set('protocolCarModel', record);
		this.show();
		this.lookupController().readProtocolCarModelData(mode, params, protocolControllerName);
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