/**
 * External Bank Action Browse SlaveTab
 *
 * @author priyanka.khatawate
 * @since 23-04-2020
 */
Ext.define('SDBP.view.planning.monetary.externalData.ExternalBankActionBrowseSlaveTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpExternalBankActionBrowseSlaveTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterDateField',
		'BC.component.grid.feature.RecordSummaryFeature',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'SDBP.EnumMetadata',
		'SDBP.component.grid.plugin.ExternalUpdateButtonPlugin',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionItemOTOModel',
		'SDBP.view.planning.monetary.externalData.ExternalBankActionBrowseSlaveTabController',
		'SDBP.view.planning.monetary.externalData.ExternalBankActionBrowseSlaveTabViewModel'
	],

	viewModel: { type: 'sdbpExternalBankActionBrowseSlaveTabViewModel' },
	controller: /*  */ 'sdbpExternalBankActionBrowseSlaveTabController',

	title: SDBP.i18n.text.VERKNUPFTE_AKTIONEN,
	listeners: {
		activate: 'onActivateRefresh'
	},
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: SDBP.EnumMetadata.grid.ExternalBankActionGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{externalBankActionBrowseStore}'
			},
			plugins: {
				ptype: 'sdbpExternalUpdateButtonPlugin',
				externalUpdateButton: {
					bind: {
						behavior: '{ExternalBankActionDataUpdateBehavior}'
					}
				}
			},
			features: [{
				ftype: 'bcRecordSummaryFeature',
				dock: 'top'
			}],
			columns: function () {
				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					externalBankActionItemOTO = SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionItemOTOModel.metadata;

				return [
					getCol({
						text: SDBP.i18n.text.NAME_AKTIONSGRUPPE,
						metadata: externalBankActionItemOTO.actionName
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSBEGINN,
						metadata: externalBankActionItemOTO.validSince,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						summaryRenderer: function (val) {
							var formattedDate = BC.utils.DateUtils.formatDate(val, BC.utils.DateUtils.formats.DATE_TIME),
								dateArray = formattedDate.split(' ');
							return dateArray[0].split(' ');
						}
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSENDE,
						metadata: externalBankActionItemOTO.validUntil,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						summaryRenderer: function (val) {
							var formattedDate = BC.utils.DateUtils.formatDate(val, BC.utils.DateUtils.formats.DATE_TIME),
								dateArray = formattedDate.split(' ');
							return dateArray[0].split(' ');
						}
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSVERANTWORTLICH,
						metadata: externalBankActionItemOTO.responsibleUserRoleName
					}),
					getCol({
						text: SDBP.i18n.text.RECHNUNGSEMPFANGER,
						metadata: externalBankActionItemOTO.invoiceRecipientUserRoleName
					}),
					getCol({
						text: SDBP.i18n.text.RECHNUNGSERSTELLER,
						metadata: externalBankActionItemOTO.invoiceIssuerName
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLT_AM,
						metadata: externalBankActionItemOTO.createdAt,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						}
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLT_DURCH,
						metadata: externalBankActionItemOTO.createdByUserName
					}),
					getCol({
						text: SDBP.i18n.text.ANZAHL,
						metadata: externalBankActionItemOTO.carCount,
						summaryType: 'record',
						summaryRenderer: BC.utils.NumberUtils.renderer()
					}),
					getCol({
						text: SDBP.i18n.text.EURO,
						metadata: externalBankActionItemOTO.amount,
						format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
						summaryType: 'record',
						summaryRenderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL_EURO)
					})
				];
			}
		}
	]
});
