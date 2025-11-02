/**
 * Customer Origin Detail Dialog
 *
 * @author bretislav.kindl
 * @since 21.06.2021
 */
Ext.define('PSAFS.view.admin.customerOrigin.CustomerOriginDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerOriginDetailDialog',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel'
	],

	width: 500,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: false,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		bindToRecord: 'dialogData',
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					modeBehavior: '{deletionBehaviour}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
				bind: {
					behavior: '{modificationPermission}'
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
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			xtype: 'bcTextField',
			labelWidth: 110,
			align: 'left',
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.customerOrigin.dialog.label.MARKETNAME,
				metadata: PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.market,
				forceSelection: true,
				bind: {
					store: '{marketNameStore}',
					permissionLevel: '{marketFieldPermissionLevel}'
				},
				listeners: {
					select: 'onMarketSelect'
				}
			},

			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.admin.customerOrigin.dialog.label.CUSTOMERCARETYPE,
				metadata: PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.customerCareType,
				defaultBindProperty: null,
				bind: {
					permissionLevel: '{customerCareFieldPermissionLevel}',
					selection: '{dialogData.customerCareType}'
				},
				enumName: PSAFS.EnumMetadata.customer.CustomerCareType.systemName
			},
			{
				xtype: 'bcBooleanCombo',
				fieldLabel: PSAFS.i18n.text.admin.customerOrigin.dialog.label.ACTIVE,
				metadata: PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.active,
				defaultBindProperty: 'value',
				allowBlank: false,
				editable: true,
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true,
				bind: {
					permissionLevel: '{customerCareFieldPermissionLevel}'
					// modeBehavior: '{activeBehavior}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.customerOrigin.dialog.label.CUSTOMERORIGINCODE,
				metadata: PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.customerOriginCode,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.customerOrigin.dialog.label.EXTERNALCUSTOMERORIGINCODE,
				metadata: PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.externalCustomerOriginCode,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.customerOrigin.dialog.label.CUSTOMERORIGINNAME,
				metadata: PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.customerOriginName,
			}
		]
	}
});