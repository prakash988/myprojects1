/**
 * District dialog
 *
 * @author adam.dressler
 * @since 18.12.2017
 */
Ext.define('PSAFS.view.admin.user.DistrictDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsDistrictDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.common.field.label.SALESAREA,

	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onAddDistrict',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onCancelDistrict'
			})
		],

		items: [{
			xtype: 'bcKeyValueCombo',
			fieldLabel: PSAFS.i18n.text.common.field.label.SALESAREA,
			width: 260,
			labelWidth: 50,
			required: true,
			allowBlank: false,
			hideEmptyLabel: true,
			defaultBindProperty: 'selection',
			bind: {
				store: '{districtComboStore}',
				selection: '{districtComboSelection}'
			}
		}]
	}
});