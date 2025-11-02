/**
 * KamDistrictDetailDialog
 *
 * @author priyanka.khatawate
 * @since 05-02-2021
 */
Ext.define('PSAFS.view.admin.kamDistrict.KamDistrictDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsKamDistrictDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.component.multiselector.MultiSelector',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.kamdistrict.KamDistrictDetailOTOModel'
	],


	width: 500,
	modal: true,
	title: PSAFS.i18n.text.KAM_DISTRICTS,
	validateOnShow: true,
	scrollable: true,

	modeHolder: true,
	bind: {
		mode: '{kamDistrictDetailDialogMode}'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bindToRecord: 'kamDistrictDetailData',
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				bind: {
					permissionLevel: '{kamDistrictDeletionPermissionLevel}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					permissionLevel: '{kamDistrictModificationPermissionLevel}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.MARKET,
				metadata: PSAFS.modelGen.admin.kamdistrict.KamDistrictDetailOTOModel.metadata.market,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					store: '{kamDistrictMarketStore}',
					permissionLevel: '{marketFieldPermissionLevel}'
				},
				listeners: {
					change: 'onMarketChange'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.KAMDISTRICTNAME_NAME,
				metadata: PSAFS.modelGen.admin.kamdistrict.KamDistrictDetailOTOModel.metadata.kamDistrictName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.RESPONSIBLEUSER_KAM,
				metadata: PSAFS.modelGen.admin.kamdistrict.KamDistrictDetailOTOModel.metadata.responsibleUser,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					store: '{kamDistrictResponsibleUserStore}'
				}
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				margin: '8 0 0 0',
				defaults: {
					labelWidth: 150,
					labelAlign: 'top',
					width: 230
				},

				items: [
					{
						xtype: 'fieldcontainer',
						fieldLabel: PSAFS.i18n.text.INCLUDED_ZIP_CODES,
						items: [
							{
								xtype: 'bcMultiSelector',
								fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
								metadata: PSAFS.modelGen.admin.kamdistrict.KamDistrictDetailOTOModel.metadata.includedZipRuleList,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								bind: {
									permissionLevel: '{zipRulesPermissionLevel}',
									store: '{includedZipCodeStore}'
								},
								scrollable: 'y',
								selectToolConfig: BC.component.Button.createButtonChoose({
									formLine: true,
									handler: function (button) {
										button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
									}
								}),
								search: {
									field: BC.modelGen.KeyValueOTOModel.metadata.text.name
								},
								height: 220,
								reset: Ext.emptyFn
							}
						]
					},
					{
						xtype: 'fieldcontainer',
						padding: '0 0 0 10px',
						fieldLabel: PSAFS.i18n.text.EXCLUDED_ZIP_CODES1,
						items: [
							{
								xtype: 'bcMultiSelector',
								fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
								metadata: PSAFS.modelGen.admin.kamdistrict.KamDistrictDetailOTOModel.metadata.excludedZipRuleList,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								bind: {
									permissionLevel: '{zipRulesPermissionLevel}',
									store: '{excludedZipCodeStore}'
								},
								scrollable: 'y',
								selectToolConfig: BC.component.Button.createButtonChoose({
									formLine: true,
									handler: function (button) {
										button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
									}
								}),
								search: {
									field: BC.modelGen.KeyValueOTOModel.metadata.text.name
								},
								height: 220,
								reset: Ext.emptyFn
							}
						]
					}
				]
			}
		]
	}
});
