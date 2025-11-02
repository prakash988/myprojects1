/**
 * Customer Payment Term List SubTab
 *
 * @author bretislav.kindl
 * @since 24.03.2023
 */
Ext.define('PSAFS.view.customer.paymentTermList.CustomerPaymentTermListSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerPaymentTermListSubTab',


	requires: [
		'BC.component.form.FormPanel',
		'BC.component.form.TextField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.grid.column.Widget',
		'Ext.layout.container.HBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel',
		'PSAFS.view.customer.paymentTermList.CustomerPaymentTermListSubTabController',
		'PSAFS.view.customer.paymentTermList.CustomerPaymentTermListSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerPaymentTermListSubTabViewModel' },
	controller: /*  */ 'psafsCustomerPaymentTermListSubTabController',

	title: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.TITLE,

	listeners: {
		render: 'onRefresh'
	},
	width: 1200,

	dockedItems: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'customerPaymentData',
			dock: 'top',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.customerVatIdent.TITLE,
					metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel.metadata.customerVatIdent,
					labelWidth: 100,
					readOnly: true,
					//modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnly,
					width: 300,
					bind: {
						fieldStyle: '{customerVatIdentStyle}'
					}
				},
				{
					xtype: 'box',
					style: 'color: red;',
					flex: 1,
					margin: '0 0 0 10',
					bind: {
						html: '{warningMsg}'
					}
				}
			]
		}
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			border: 1,
			bind: {
				store: '{paymentDataGridStore}',
				gridConfig: '{paymentDataGridConfig}',
				selection: '{paymentDataSelectedRecord}'
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onPaymentTermAdd',
						hidden: true,
						bind: {
							tooltip: '{createPaymentTermBtnTooltip}',
							permissionLevel: '{customerPaymentTermCreationPermissionLevel}',
							style: '{createPaymentTermBtnStyle}'
						},
					}),
					PSAFS.component.Button.createButtonDetail({
						handler: 'onPaymentTermDetail',
						hidden: true,
						bind: {
							behavior: '{customerPaymentTermViewingPermissionLevel}'
						}
					}),
					PSAFS.component.Button.createButtonDelete({
						handler: 'onPaymentTermCancellation',
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGridPanel.btn.cancellation.TEXT,
						hidden: true,
						bind: {
							behavior: '{customerPaymentTermCancellationPermissionLevel}'
						}
					}),
					PSAFS.component.Button.createButtonDelete({
						handler: 'onPaymentTermTermination',
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGridPanel.btn.cancellation.TEXT,
						hidden: true,
						bind: {
							behavior: '{customerPaymentTermTerminationPermissionLevel}'
						}
					}),

				],
				prependButtons: true,
			},
			listeners: {
				itemdblclick: 'onGridItemClick'
			},
			plugins: [
				{
					ptype: 'bcCellEditingPlugin',
					clicksToEdit: 1,
					listeners: {
						beforeedit: 'onBeforeCellEdit'
					}
				}
			],
			width: 1050,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermBrowseViewOTOModel.metadata.customerPaymentTermListExportPermissionLevel.name
			},
			columns: function () {
				const metaData = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.STATE,
						tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.STATE,
						metadata: metaData.state,
						cellTooltip: true,
						editor: {},
						renderer: 'onStateRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.PAYMENTTERMLEADTYPENAME,
						tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.PAYMENTTERMLEADTYPENAME,
						metadata: metaData.paymentTermLeadTypeName,
						cellTooltip: true,
						renderer: 'onColumnRender'
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.LEADTIMEINDAYS,
						tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.LEADTIMEINDAYS,
						metadata: metaData.leadTimeInDays,
						renderer: 'onLeadTimeInDaysRenderer',
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.VALIDSINCE,
						tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.VALIDSINCE,
						metadata: metaData.validSince,
						cellTooltip: true,
						renderer: 'onDateColumnRender'
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.VALIDUNTIL,
						tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.VALIDUNTIL,
						metadata: metaData.validUntil,
						cellTooltip: true,
						renderer: 'onDateColumnRender'
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.CREATEDBYUSERNAME,
						tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.CREATEDBYUSERNAME,
						metadata: metaData.createdByUserName,
						cellTooltip: true,
						renderer: 'onColumnRender'
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.CREATEDAT,
						tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.CREATEDAT,
						metadata: metaData.createdAt,
						cellTooltip: true,
						renderer: 'onDateColumnRender'
					}),
					{
						xtype: 'widgetcolumn',
						formLine: true,
						width: 140,
						locked: true,
						widget: {
							xtype: 'container',
							bind: {
								hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
							},
							items: [
								PSAFS.component.Button.createButton({
									text: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.text.WORKFLOW,
									tooltip: PSAFS.i18n.text.customer.contract.CustomerContractSubTab.browseGrid.column.tooltip.WORKFLOW,
									formLine: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1, // A small buffer is added so that record get added to the event
										click: 'onCustomerPaymentTermApprovalListViewingClick'
									},
									bind: {
										permissionLevel: '{record.customerPaymentTermApprovalListViewingPermissionLevel}'
									}
								})
							]
						}
					}
				]
			}
		},
	]
});