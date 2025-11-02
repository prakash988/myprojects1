/**
 * CustomerInterestDetailDialog
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.customer.interest.CustomerInterestDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerInterestDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CustomerInterestDetailOTOModel'
	],

	width: 400,
	closable: false,
	constrain: true,
	modal: true,

	modeHolder: true,
	autoForceMode: true,
	bind: {
		mode: '{dialogMode}'
	},

	validateOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogData',
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				bind: {
					modeBehavior: '{interestDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{interestModificationPermission}'
				}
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
			{
				xtype: 'bcCheckBox',
				metadata: PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.active,
				fieldLabel: PSAFS.i18n.text.customer.field.label.ACTIVE
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				enumName: PSAFS.EnumMetadata.customer.CustomerInterestType.systemName,
				fieldLabel: PSAFS.i18n.text.customer.interest.field.label.CUSTOMERINTERESTTYPE,
				metadata: PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestType,
				forceSelection: true,
				bind: {
					modeBehavior: '{customerInterestTypeComboPermission}'
				},
				listeners: {
					change: 'onInterestTypeChange'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				reference: 'customerInterestGroupCombo',
				fieldLabel : PSAFS.i18n.text.customer.interest.field.label.INTERESTGROUP,
				metadata: PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestGroup,
				forceSelection: true,
				bind: {
					store: '{customerInterestGroupStore}'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel : PSAFS.i18n.text.customer.interest.field.label.INTEREST,
				metadata : PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestName,
				margin: '3 0 5 0'
			}
		]
	}
});