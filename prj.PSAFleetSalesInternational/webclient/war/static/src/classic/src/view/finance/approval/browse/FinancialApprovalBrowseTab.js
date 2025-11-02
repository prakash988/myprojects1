/**
 * Financial Approval Browse Tab
 *
 * @author bretislav.kindl
 * @since 13.05.2022
 */
Ext.define('PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.FinancialApprovalBrowseViewOTOModel',
		'PSAFS.modelGen.finance.approval.FinancialApprovalItemOTOModel',
		'PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTabController',
		'PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTabModel'
	],


	viewModel: {
		type: 'psafsFinancialApprovalBrowseTabModel'
	},

	controller: 'psafsFinancialApprovalBrowseTabController',


	title: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.TITLE,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.btn.NEW_CLIENT_APPROVAL,
			handler: 'onNewApproval',
			modeBehavior: null,
			bind: {
				permissionLevel: '{financialApprovalCreationPermissionLevel}'
			}
		}),
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.finance.approval.FinancialApprovalBrowseViewOTOModel.metadata.financialApprovalListExportPermissionLevel.name,
			},
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonDetail({
						handler: 'onApprovalDetail',
						disabled: true,
						modeBehavior: undefined,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					BC.component.Button.createButtonExport({
						handler: 'onApprovalReportGeneration',
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.FINANCIALAPPROVALREPORT,
						bind: {
							permissionLevel: '{financialApprovalReportGenerationPermissionLevel}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onApprovalDetail'
			},
			flex: 1,
			columns: function () {
				const m = PSAFS.modelGen.finance.approval.FinancialApprovalItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CUSTOMERNATIONALIDENT,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CUSTOMERNATIONALIDENT_TOOLTIP,
						metadata: m.customerNationalIdent,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CUSTOMERLEGALNAME,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CUSTOMERLEGALNAME_TOOLTIP,
						metadata: m.customerLegalName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALTYPENAME,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALTYPENAME_TOOLTIP,
						metadata: m.financialApprovalTypeName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALCODE,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALCODE_TOOLTIP,
						metadata: m.financialApprovalCode,
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.protocolCodeColumn(m.protocolCode, m.protocolId),
					PSAFS.component.grid.ColumnFactory.protocolRequestCodeColumn(m.protocolRequestCode, m.protocolRequestId),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.PROFITABILITYSTUDYCODE,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.PROFITABILITYSTUDYCODE_TOOLTIP,
						metadata: m.profitabilityStudyCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.PROFITABILITYSTUDYCREATEDAT,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.PROFITABILITYSTUDYCREATEDAT_TOOLTIP,
						metadata: m.profitabilityStudyCreatedAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALSTATE,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALSTATE_TOOLTIP,
						metadata: m.financialApprovalState,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CANCELLATIONREASON,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CANCELLATIONREASON_TOOLTIP,
						metadata: m.cancellationReason,
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.confidentialColumn(m.confidential),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.MARKETNAME,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.MARKETNAME_TOOLTIP,
						metadata: m.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'finance/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.MANDANT,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.MANDANT_TOOLTIP,
						metadata: m.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'finance/readAvailableFilterMandantList.json'
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.financialApproval.browse.FinancialApprovalBrowseTab.column.ORIGINTYPE,
						tooltip: PSAFS.i18n.text.financialApproval.browse.FinancialApprovalBrowseTab.column.ORIGINTYPE_TOOLTIP,
						metadata: m.originType,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						align: 'center',
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							iconMapper: PSAFS.IconClassMap,
							matchFieldWidth: false,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.RESPONSIBLEUSERNAME,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.RESPONSIBLEUSERNAME_TOOLTIP,
						metadata: m.responsibleUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.SALESTYPE,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.SALESTYPE_TOOLTIP,
						metadata: m.salesType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.DEALTYPENAME,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.DEALTYPENAME_TOOLTIP,
						metadata: m.dealTypeName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.BUYBACKTYPE,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.BUYBACKTYPE_TOOLTIP,
						metadata: m.buybackType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCINGTYPE,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCINGTYPEM_TOOLTIP,
						metadata: m.financingType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CUSTOMERCATEGORYNAME,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.CUSTOMERCATEGORYNAME_TOOLTIP,
						metadata: m.customerCategoryName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.INTERNATIONAL,
						tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.INTERNATIONAL_TOOLTIP,
						metadata: m.international,
						cellTooltip: true,
						filter: {
							iconMapper: PSAFS.IconClassMap,
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.financialApproval.browse.FinancialApprovalBrowseTab.column.TEXT,
						tooltip: PSAFS.i18n.text.financialApproval.browse.FinancialApprovalBrowseTab.column.TOOLTIP,
						metadata: m.pendingFinancialApprovalAuthorizationGroupNames,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							dataType: 'BCcDataId',
							bind: {
								store: '{availableFilterFinancialApprovalAuthorizationGroupStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.browse.FinancialApprovalBrowseTab.column.text.REFERENCEPROPERTY,
						tooltip: PSAFS.i18n.text.view.finance.approval.browse.FinancialApprovalBrowseTab.column.tooltip.REFERENCEPROPERTY,
						metadata: m.referenceProperty,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.browse.FinancialApprovalBrowseTab.column.text.OPPORTUNITYIDPROPERTY,
						tooltip: PSAFS.i18n.text.view.finance.approval.browse.FinancialApprovalBrowseTab.column.tooltip.OPPORTUNITYIDPROPERTY,
						metadata: m.opportunityIdProperty,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.browse.FinancialApprovalBrowseTab.column.text.CUSTOMERNAMEPROPERTY,
						tooltip: PSAFS.i18n.text.view.finance.approval.browse.FinancialApprovalBrowseTab.column.tooltip.CUSTOMERNAMEPROPERTY,
						metadata: m.customerNameProperty,
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(m.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(m.changedByUserName),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(m.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(m.createdByUserName)
				]
			}
		}
	]
});