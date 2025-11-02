/**
 * CustomerContactPersonDialog
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */
Ext.define('PSAFS.view.customer.person.CustomerContactPersonDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerContactPersonDialog',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button'
	],

	width: 400,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: true,

	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},

	cls: 'adjust-subTab-dlg-position',

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogData',
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onDlgEdit',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 80,
			sidePadding: 0,
			height: 22,
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [

		]
	}
});