/**
 * Grid ColumnFactory - collection of predefined columns
 *
 * @author petr.darbujan
 * @since 07.09.2023
 */
Ext.define('PSAFS.component.grid.ColumnFactory', {

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.store.KeyValueStore'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
		'BC.utils.LinkUtils',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n'
	],


	statics: {

		/**
		 * Brand column
		 *
		 * @param {Object} metadata
		 * @param {String} url
		 * @return {Ext.grid.column.Column}
		 */
		brandFilterColumn: function (metadata, url) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.BRAND,
				tooltip: PSAFS.i18n.text.BRAND,
				metadata: metadata,
				filter: {
					xtype: 'bcMandantColumnFilter',
					storeLoadUrl: url
				},
				cellTooltip: true
			});
		},

		/**
		 * Market column
		 *
		 * @param {Object} metadata
		 * @param {String} url
		 * @return {Ext.grid.column.Column}
		 */
		marketFilterColumn: function (metadata, url) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.MARKET,
				tooltip: PSAFS.i18n.text.MARKET,
				metadata: metadata,
				filter: {
					xtype: 'bcKeyValueCombo',
					operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
					store: {
						type: 'bcKeyValueStore',
						url: url,
						addEmptyValue: true
					}
				},
				cellTooltip: true
			});
		},

		/**
		 * Confidential column
		 *
		 * @param {Object} metadata
		 * @param {String} [cls]
		 * @return {Ext.grid.column.Column}
		 */
		confidentialColumn: function (metadata, cls) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.component.grid.ColumnFactory.column.confidential.TEXT,
				tooltip: PSAFS.i18n.text.component.grid.ColumnFactory.column.confidential.TOOLTIP,
				metadata: metadata,
				cls: cls,
				//cellTooltip: true,
				renderer: function (val, meta, record) {
					let text = '';
					if (val) {
						text = PSAFS.i18n.text.component.grid.ColumnFactory.column.confidential.TRUE_TEXT;
						//meta.tdCls = 'confidentialCls';
					} else {
						text = PSAFS.i18n.text.component.grid.ColumnFactory.column.confidential.FALSE_TEXT;
						//meta.tdCls = 'nonConfidentialCls';
					}
					return text;
				}
			});
		},
		createdDateColumn: function (metadata) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.createdDateColumn.TEXT,
				tooltip: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.createdDateColumn.TOOLTIP,
				metadata: metadata,
				cellTooltip: true,
			});
		},
		createdByUserColumn: function (metadata) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.createdByUserColumn.TEXT,
				tooltip: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.createdByUserColumn.TOOLTIP,
				metadata: metadata,
				cellTooltip: true,
			});
		},
		changedDateColumn: function (metadata) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.changedDateColumn.TEXT,
				tooltip: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.changedDateColumn.TOOLTIP,
				metadata: metadata,
				cellTooltip: true,
			});
		},
		changedByUserColumn: function (metadata) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.changedByUserColumn.TEXT,
				tooltip: PSAFS.i18n.text.text.component.grid.ColumnFactory.column.changedByUserColumn.TOOLTIP,
				metadata: metadata,
				cellTooltip: true,
			});
		},


		protocolCodeColumn: function (metadata, idMetadata) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.component.grid.ColumnFactory.column.PROTOCOLCODE,
				tooltip: PSAFS.i18n.text.component.grid.ColumnFactory.column.PROTOCOLCODE_TOOLTIP,
				metadata: metadata,
				cellTooltip: true,
				renderer: function (value, metaData, record) {
					return BC.utils.LinkUtils.generateLink(value, function () {
						PSAFS.MainTabPanel.openProtocolDetailTab(record.get(idMetadata.name));
					});
				}
			});
		},

		protocolRequestCodeColumn: function (metadata, idMetadata) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.component.grid.ColumnFactory.column.PROTOCOLCODE1,
				tooltip: PSAFS.i18n.text.component.grid.ColumnFactory.column.PROTOCOLCODE_TOOLTIP1,
				metadata: metadata,
				cellTooltip: true,
				renderer: function (value, metaData, record) {
					return BC.utils.LinkUtils.generateLink(value, function () {
						PSAFS.MainTabPanel.openProtocolDetailTab(record.get(idMetadata.name));
					});
				}
			});
		},

		customerNationalIdentColumn: function (metadata, idMetadata = null) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
				tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_CODE1,
				metadata: metadata,
				cellTooltip: true,
				renderer: function (value, metaData, record) {
					return (idMetadata)
						? BC.utils.LinkUtils.generateLink(value, function () {
							PSAFS.MainTabPanel.openCustomerDetailTab(record.get(idMetadata.name))
						})
						: value;
				}
			});
		},

		customerLegalNameColumn: function (metadata, idMetadata = null) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.customer.field.label.CUSTOMER_LEGAL_NAME,
				tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_LEGAL_NAME,
				metadata: metadata,
				cellTooltip: true,
				renderer: function (value, metaData, record) {
					return (idMetadata)
						? BC.utils.LinkUtils.generateLink(value, function () {
							PSAFS.MainTabPanel.openCustomerDetailTab(record.get(idMetadata.name))
						})
						: value;
				}
			});
		},

		financialApprovalCodeColumn: function (metadata, idMetadata = null) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALCODE,
				tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.FINANCIALAPPROVALCODE_TOOLTIP,
				metadata: metadata,
				cellTooltip: true,
				renderer: function (value, metaData, record) {
					return (idMetadata)
						? BC.utils.LinkUtils.generateLink(value, function () {
							PSAFS.MainTabPanel.openFinancialApprovalDetail(record.get(idMetadata.name))
						})
						: value;
				}
			});
		},

		profitabilityStudyCodeColumn: function (metadata) {
			return BC.utils.ClassicGridUtils.getColumnByType({
				text: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.PROFITABILITYSTUDYCODE,
				tooltip: PSAFS.i18n.text.view.financialApproval.browse.FinancialApprovalBrowseTab.column.PROFITABILITYSTUDYCODE_TOOLTIP,
				metadata: metadata,
				cellTooltip: true,
			});
		},



	}
});