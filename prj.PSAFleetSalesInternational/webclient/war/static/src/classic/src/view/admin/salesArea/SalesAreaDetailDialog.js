/**
 * SalesArea Detail Dialog
 *
 * @author jaroslav.rulisek
 * @since 06-08-2021
 */
Ext.define('PSAFS.view.admin.salesArea.SalesAreaDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSalesAreaDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.component.multiselector.MultiSelectorField',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel'
	],


	width: 500,
	modal: true,
	title: PSAFS.i18n.text.view.admin.salesArea.SalesAreaDetailDialog.TITLE,
	validateOnShow: true,
	scrollable: true,

	modeHolder: true,
	bind: {
		mode: '{salesAreaDetailDialogMode}'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bindToRecord: 'detailData',
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					permissionLevel: '{detailData.' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.salesAreaDeletionPermissionLevel.name + '}',
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					permissionLevel: '{detailData.' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.salesAreaModificationPermissionLevel.name + '}',
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 190,
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.MARKET,
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.market,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.marketFieldPermissionLevel.name,
				bind: {
					store: '{marketStore}'
				},
				listeners: {
					select: 'onMarketSelect'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.BRAND,
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.mandant,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.mandantFieldPermissionLevel.name,
				forceSelection: true,
				editable: false,
				bind: {
					store: '{mandantStore}'
				},
				listeners: {
					select: 'onMandantSelect'
				}
			},
			{
				xtype: 'bcTextField',
				bind: {
					fieldLabel: '{salesAreaNameText}'
				},
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.salesAreaName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.view.admin.salesArea.SalesAreaDetailDialog.field.BUSINESSTYPE,
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.businessType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				permissionLevel: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.businessTypeFieldPermissionLevel,
				enumName: PSAFS.EnumMetadata.system.DealerBusinessType.systemName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.view.admin.salesArea.SalesAreaDetailDialog.field.REGIONNAME,
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.regionName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				permissionLevel: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.regionFieldPermissionLevel.name
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.salesArea.SalesAreaDetailDialog.RESPONSIBLEUSER,
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.responsibleUser,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.responsibleUserFieldPermissionLevel.name,
				queryParam: 'searchPattern',
				forceSelection: true,
				queryCaching: false,
				bind: {
					store: '{salesAreaResponsibleUserStore}'
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.salesArea.SalesAreaDetailDialog.ISDEFAULT,
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.isDefault,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.isDefaultFieldPermissionLevel
			},
			{
				xtype: 'bcMultiSelectorField',
				fieldLabel: PSAFS.i18n.text.admin.salesArea.SalesAreaDetailDialog.DEALERSALESAREAFIELDPERMISSIONLEVEL,
				metadata: PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.dealerSalesAreaList,
				bind: {
					permissionLevel: '{' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.dealerSalesAreaFieldPermissionLevel.name + '}'
				},
				margin: '5 0 0 0',
				multiSelector: {
					reloadSearchStoreOnPopupExpand: true,
					selectToolConfig: BC.component.Button.createButtonChoose({
						formLine: true,
						bind: {
							behavior: '{dealerSalesAreaListSelectButtonBehavior}'
						}
					}),
					search: {
						field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						bind: {
							store: '{availableDealerSalesAreaStore}'
						}
					},
					height: 100,
					maxHeight: 250
				}

			}
		]
	}
});