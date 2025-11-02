/**
 * Payment Term Approval Browse Tab
 *
 * @author bretislav.kindl
 * @since 25.04.2023
 */
Ext.define('PSAFS.view.customer.paymentterm.approval.browse.CustomerPaymentTermApprovalBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerPaymentTermApprovalBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'BC.utils.LinkUtils',
		'Ext.toolbar.Separator',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalBrowseViewOTOModel',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalItemOTOModel',
		'PSAFS.view.customer.paymentterm.approval.browse.CustomerPaymentTermApprovalBrowseTabController',
		'PSAFS.view.customer.paymentterm.approval.browse.CustomerPaymentTermApprovalBrowseTabModel'
	],


	viewModel: { type: 'psafsCustomerPaymentTermApprovalBrowseTabModel' },
	controller: /*  */ 'psafsCustomerPaymentTermApprovalBrowseTabController',

	title: PSAFS.i18n.text.admin.paymentTermApproval.PaymentTermApprovalBrowseTab.TITLE,
	bind: {
		title: '{title}'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			cls: 'bc-cell-editing bc-mode-edit',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			enableColumnMove: false,
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonDetail({
						handler: 'onOpenDetail',
						bind: {
							behavior: '{detailButtonBehaviour}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				beforegridreconfigure: 'onBeforeGridReconfigure',
				cellclick: 'onGridCellClick',
				itemdblclick: 'onOpenDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalBrowseViewOTOModel.metadata.customerPaymentTermApprovalExportListPermissionLevel.name
			},

			fit: 1,
			columns: function () {
				const metaData = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.marketName.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.marketName.TOOLTIP,
						metadata: metaData.marketName,
						renderer: 'defaultColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerPaymentTermApprovalCode.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerPaymentTermApprovalCode.TOOLTIP,
						metadata: metaData.customerPaymentTermApprovalCode,
						renderer: 'defaultColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerNationalIdent.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerNationalIdent.TOOLTIP,
						metadata: metaData.customerNationalIdent,
						renderer: 'defaultColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerLegalName.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerLegalName.TOOLTIP,
						metadata: metaData.customerLegalName,
						renderer: 'defaultColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.zip.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.zip.TOOLTIP,
						metadata: metaData.zip,
						renderer: 'defaultColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.city.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.city.TOOLTIP,
						metadata: metaData.city,
						renderer: 'defaultColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerVatIdent.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerVatIdent.TOOLTIP,
						metadata: metaData.customerVatIdent,
						renderer: 'defaultColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerRelationType.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerRelationType.TOOLTIP,
						metadata: metaData.customerRelationType,
						renderer: 'customerRelationTypeRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.paymentTermLeadTimeTypeName.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.paymentTermLeadTimeTypeName.TOOLTIP,
						metadata: metaData.paymentTermLeadTimeTypeName,
						suppressFilterContextMenu: true,
						renderer: 'defaultColumnRender',
						cellTooltip: true,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							dataType: 'BCcDataId',
							forceSelection: true,
							bind: {
								store: '{paymentTermLeadTimeTypeNameStore}'
							}
						},
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.leadTimeInDays.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.leadTimeInDays.TOOLTIP,
						metadata: metaData.leadTimeInDays,
						renderer: 'leadTimeInDaysRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.validSince.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.validSince.TOOLTIP,
						metadata: metaData.validSince,
						renderer: 'dateColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.validUntil.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.validUntil.TOOLTIP,
						metadata: metaData.validUntil,
						renderer: 'dateColumnRender',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerPaymentTermApprovalState.TEXT,
						tooltip: PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.customerPaymentTermApprovalState.TOOLTIP,
						metadata: metaData.customerPaymentTermApprovalState,
						renderer: 'customerPaymentTermApprovalStateRenderer',
						cellTooltip: true
					})
				]
			}
		}
	]
}, function (Class) {
	BC.utils.LinkUtils.registerNamedLink(PSAFS.EnumMetadata.system.ViewType.constants.CUSTOMER_PAYMENT_TERM_APPROVAL_DETAIL.name, function (idCPTA) {
		PSAFS.MainTabPanel.openTab({
			xtype: Class.xtype,
			viewModel: {
				data: {
					customerPaymentTermApprovalId: idCPTA
				}
			}
		});
	})
});