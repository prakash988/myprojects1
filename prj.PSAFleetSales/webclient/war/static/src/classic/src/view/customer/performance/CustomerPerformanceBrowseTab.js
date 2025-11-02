/**
 * CustomerPerformanceBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 13-03-2018
 */
Ext.define('PSAFS.view.customer.performance.CustomerPerformanceBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerPerformanceBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.feature.Summary',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel',
		'PSAFS.modelGen.customer.performance.CustomerPerformanceBrowseViewOTOModel',
		'PSAFS.view.customer.performance.CustomerPerformanceBrowseTabController',
		'PSAFS.view.customer.performance.CustomerPerformanceBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.carbonus.CustomerCarBonusBrowseTab',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.customer.performance.CustomerSalesTargetDetailDialog',
		'PSAFS.view.dealer.DealerDetailTab'
	],

	viewModel: { type: 'psafsCustomerPerformanceBrowseTabViewModel' },
	controller: /*  */ 'psafsCustomerPerformanceBrowseTabController',

	title: PSAFS.i18n.text.customer.performance.title.CUSTOMER_PERFORMANCE,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	lazyItems: [{
		xtype: 'psafsCustomerSalesTargetDetailDialog',
		lazyConfigName: 'customerSalesTargetDetailDialog',
		listeners: {
			dataChanged: 'onRefresh'
		}
	}],

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	getDealerDetailTabConfig: function () {
		return { xtype: 'psafsDealerDetailTab' };
	},

	getCustomerCarBonusBrowseTabConfig: function () {
		return { xtype: 'psafsCustomerCarBonusBrowseTab' };
	},

	bbar: [
		'->',
		BC.component.Button.createButtonDetail({
			handler: 'onClickSalesTargetDetail',
			highlight: true,
			text: PSAFS.i18n.text.customer.performance.btn.SELECTCURRENTYEAR,
			bind: {
				disabled: '{!selectedRecord}'
			}
		}),
		BC.component.Button.createButtonDetail({
			handler: 'onPlannedYearSalesTargetDetail',
			highlight: true,
			text: PSAFS.i18n.text.customer.performance.btn.SELECTNEXTYEAR,
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onClickSalesTargetDetail'
			},
			features: [{
				ftype: 'summary',
				dock: 'top'
			}],
			viewConfig: {
				listeners: {
					cellcontextmenu: 'onCellContextMenu'
				}
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.performance.CustomerPerformanceBrowseViewOTOModel.metadata.customerPerformanceListExportPermissionLevel.name
			},
			columns: function () {
				var grid = this,
					metaData = PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
						tooltip: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
						metadata: metaData.businessCustomerNumber,
						renderer: 'customerLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.ISNEWCUSTOMER,
						tooltip: PSAFS.i18n.text.customer.performance.grid.ISNEWCUSTOMER,
						metadata: metaData.isNewCustomer,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.NAME,
						tooltip: PSAFS.i18n.text.common.field.label.NAME,
						metadata: metaData.customerName,
						renderer: 'customerLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STREET,
						tooltip: PSAFS.i18n.text.common.field.label.STREET,
						metadata: metaData.street,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STREETNUMBER,
						tooltip: PSAFS.i18n.text.common.field.label.STREETNUMBER,
						metadata: metaData.streetNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.ZIP,
						tooltip: PSAFS.i18n.text.common.field.label.ZIP,
						metadata: metaData.zip,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.CITY,
						tooltip: PSAFS.i18n.text.common.field.label.CITY,
						metadata: metaData.city,
						renderer: function (value, meta, record, rowIndex, colIndex, store, view) {
							if (record.get(metaData.isTotal.name) === true) {
								view.on('refresh', function () {
									view.addRowCls(rowIndex, 'totalRowCls');
								}, this, {
									single: true
								});
							}
							return value;
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
						tooltip: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
						metadata: metaData.dealerNumber,
						renderer: 'dealerLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
						tooltip: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
						metadata: metaData.dealerName,
						renderer: 'dealerLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
						tooltip: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
						metadata: metaData.responsibleSalesAreaKamUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.grid.field.label.CLASSIFICATION,
						tooltip: PSAFS.i18n.text.customer.grid.field.label.CLASSIFICATION,
						metadata: metaData.customerClassificationName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
						tooltip: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
						metadata: metaData.customerType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.customer.CustomerType.systemName,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMERRELATIONTYPE,
						tooltip: PSAFS.i18n.text.customer.field.label.CUSTOMERRELATIONTYPE,
						metadata: metaData.customerRelationType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.customer.CustomerRelationType.systemName,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
						tooltip: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
						metadata: metaData.contractTypeName,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							bind: {
								store: '{contractTypeNameStore}'
							},
							listConfig: {
								minWidth: 240
							},
							getSubmitValue: function () {

								var rawValue = this.getRawValue();
								return rawValue;
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.CONTRACTUSAGETYPE,
						tooltip: PSAFS.i18n.text.customer.performance.grid.CONTRACTUSAGETYPE,
						metadata: metaData.contractUsageType,
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'customer/readAvailableCustomerContractUsageType.json',
								tContext: '{tContext}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.PREV_FR_APPLICATIONS,
						tooltip: PSAFS.i18n.text.customer.performance.grid.tooltip.PREV_FR_APPLICATIONS,
						metadata: metaData.previousYearFirstRegistrationDateBasedApplications,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.previousYearFirstRegistrationDateBasedApplications.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						renderer: 'contractLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.PREV_SC_APPLICATIONS,
						tooltip: PSAFS.i18n.text.customer.performance.grid.tooltip.PREV_SC_APPLICATIONS,
						metadata: metaData.previousYearSalesContractDateBasedApplications,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.previousYearSalesContractDateBasedApplications.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						renderer: 'contractLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.QUARTER_TARGET,
						tooltip: PSAFS.i18n.text.customer.performance.grid.QUARTER_TARGET,
						metadata: metaData.currentQuarterSalesTarget,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentQuarterSalesTarget.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.QUARTER_FR_APPLICATIONS,
						tooltip: PSAFS.i18n.text.customer.performance.grid.tooltip.QUARTER_FR_APPLICATIONS,
						metadata: metaData.currentQuarterFirstRegistrationDateBasedApplications,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentQuarterFirstRegistrationDateBasedApplications.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						renderer: 'contractLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.QUARTER_FR_PERCENTAGE,
						tooltip: PSAFS.i18n.text.customer.performance.grid.QUARTER_FR_PERCENTAGE,
						metadata: metaData.currentQuarterFirstRegistrationDateBasedPercentage,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentQuarterFirstRegistrationDateBasedPercentage.name);
						},
						summaryRenderer: 'summaryPercentageRenderer',
						isTpl: true,
						renderer: 'percentageRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.QUARTER_SC_APPLICATIONS,
						tooltip: PSAFS.i18n.text.customer.performance.grid.tooltip.QUARTER_SC_APPLICATIONS,
						metadata: metaData.currentQuarterSalesContractDateBasedApplications,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentQuarterSalesContractDateBasedApplications.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						renderer: 'contractLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.QUARTER_SR_PERCENTAGE,
						tooltip: PSAFS.i18n.text.customer.performance.grid.QUARTER_SR_PERCENTAGE,
						metadata: metaData.currentQuarterSalesContractDateBasedPercentage,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentQuarterSalesContractDateBasedPercentage.name);
						},
						summaryRenderer: 'summaryPercentageRenderer',
						isTpl: true,
						renderer: 'percentageRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.YEAR_TARGET,
						tooltip: PSAFS.i18n.text.customer.performance.grid.YEAR_TARGET,
						metadata: metaData.currentYearSalesTarget,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentYearSalesTarget.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.YEAR_FR_APPLICATIONS,
						tooltip: PSAFS.i18n.text.customer.performance.grid.tooltip.YEAR_FR_APPLICATIONS,
						metadata: metaData.currentYearFirstRegistrationDateBasedApplications,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentYearFirstRegistrationDateBasedApplications.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						renderer: 'contractLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.YEAR_FR_PERCENTAGE,
						tooltip: PSAFS.i18n.text.customer.performance.grid.YEAR_FR_PERCENTAGE,
						metadata: metaData.currentYearFirstRegistrationDateBasedPercentage,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentYearFirstRegistrationDateBasedPercentage.name);
						},
						summaryRenderer: 'summaryPercentageRenderer',
						isTpl: true,
						renderer: 'percentageRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.YEAR_SC_APPLICATIONS,
						tooltip: PSAFS.i18n.text.customer.performance.grid.tooltip.YEAR_SC_APPLICATIONS,
						metadata: metaData.currentYearSalesContractDateBasedApplications,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentYearSalesContractDateBasedApplications.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						renderer: 'contractLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.YEAR_SC_PERCENTAGE,
						tooltip: PSAFS.i18n.text.customer.performance.grid.YEAR_SC_PERCENTAGE,
						metadata: metaData.currentYearSalesContractDateBasedPercentage,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.currentYearSalesContractDateBasedPercentage.name);
						},
						summaryRenderer: 'summaryPercentageRenderer',
						isTpl: true,
						renderer: 'percentageRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.performance.grid.NEXT_TARGET,
						tooltip: PSAFS.i18n.text.customer.performance.grid.NEXT_TARGET,
						metadata: metaData.nextYearSalesTarget,
						summaryType: function () {
							return grid.lookupViewModel().get('summaryData.' + metaData.nextYearSalesTarget.name);
						},
						summaryRenderer: 'cSummaryRenderer',
						isTpl: true,
						cellTooltip: true
					})
				]
			}  //columns end

		}  // browseGrid end
	]
});
