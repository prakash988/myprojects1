/**
 * External System Export Scheduler Dialog
 *
 * @author petr.darbujan
 * @since 23.02.2021
 */
Ext.define('PSAFS.view.admin.system.ExternalSystemExportSchedulerDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsExternalSystemExportSchedulerDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.multiselector.MultiSelectorField',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.extsys.ExternalSystemExportSchedulerOTOModel',
		'PSAFS.view.admin.system.ExternalSystemExportSchedulerDialogController',
		'PSAFS.view.admin.system.ExternalSystemExportSchedulerDialogViewModel'
	],


	viewModel: { type: 'psafsExternalSystemExportSchedulerDialogModel' },
	controller: /*  */ 'psafsExternalSystemExportSchedulerDialogController',

	title: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.TITLE,
	modal: true,
	width: 550,

	listeners: {
		render: 'onDialogRender'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		bindToRecord: 'schedulerData',
		buttons: [
			PSAFS.component.Button.createButtonOk({
				handler: 'onOK',
				formBind: true
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCancel',
			})
		],
		defaults: {
			labelWidth: 250,
		},
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.field.exportType.TITLE,
				metadata: PSAFS.modelGen.extsys.ExternalSystemExportSchedulerOTOModel.metadata.exportType,
				enumName: 'BCnExternalSystemExportType',
				allowBlank: false,
				forceSelection: true,
				listeners: {
					select: 'onExportTypeSelect'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.field.market.TITLE,
				metadata: PSAFS.modelGen.extsys.ExternalSystemExportSchedulerOTOModel.metadata.market,
				allowBlank: false,
				forceSelection: true,
				queryCaching: false,
				bind: {
					store: '{marketStore}',
					behavior: '{marketBehavior}'
				}
				,
				listeners: {
					select: 'onMarketSelect'
				}
			}, {
				xtype: 'bcMultiSelectorField',
				fieldLabel: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.field.mandantList.TITLE,
				metadata: PSAFS.modelGen.extsys.ExternalSystemExportSchedulerOTOModel.metadata.mandantList,
				name: 'mandantList',
				bind: {
					behavior: '{mandantBehavior}'
				},
				// listeners: {
				// 	change: 'onPromoCodeChange'
				// },
				multiSelector: {
					reloadSearchStoreOnPopupExpand: true,
					// bind: {
					// 	store: '{mandantStore}'
					// },
					search: {
						bind: {
							store: '{mandantSearchStore}'
						}
					},
					height: 150,
				},
				//height: 150,
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.system.ExternalSystemExportSchedulerDialog.ONLYACTIVEORAPPROVEDPROTOCOLSINCLUDED,
				metadata: PSAFS.modelGen.extsys.ExternalSystemExportSchedulerOTOModel.metadata.onlyActiveOrApprovedProtocolsIncluded,
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.system.ExternalSystemExportSchedulerDialog.EXPORTFULLCUSTOMERHIERARCHY,
				metadata: PSAFS.modelGen.extsys.ExternalSystemExportSchedulerOTOModel.metadata.exportFullCustomerHierarchy,
				bind: {
					behavior: '{exportFullCustomerHierarchyBehavior}'
				},
				listeners: {
					change: 'onCustomerHierarchyOptionChange'
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.system.ExternalSystemExportSchedulerDialog.INCLUDEHISTORICCUSTOMERRELATIONS,
				metadata: PSAFS.modelGen.extsys.ExternalSystemExportSchedulerOTOModel.metadata.includeHistoricCustomerRelations,
				bind: {
					behavior: '{includeHistoricCustomerRelationsBehavior}'
				}
			}
		]
	}
});