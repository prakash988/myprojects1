/**
 * External Incentive Action Browse SlaveTab
 *
 * @author priyanka.khatawate
 * @since 07-05-2020
 */
Ext.define('SDBP.view.planning.monetary.externalData.ExternalIncentiveActionBrowseSlaveTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpExternalIncentiveActionBrowseSlaveTab',

	requires: [
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterDateField',
		'BC.component.grid.feature.RecordSummaryFeature',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'SDBP.EnumMetadata',
		'SDBP.component.grid.plugin.ExternalUpdateButtonPlugin',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionItemOTOModel',
		'SDBP.view.planning.monetary.externalData.ExternalIncentiveActionBrowseSlaveTabController',
		'SDBP.view.planning.monetary.externalData.ExternalIncentiveActionBrowseSlaveTabViewModel'
	],

	viewModel: { type: 'sdbpExternalIncentiveActionBrowseSlaveTabViewModel' },
	controller: /*  */ 'sdbpExternalIncentiveActionBrowseSlaveTabController',

	title: SDBP.i18n.text.VERKNUPFTE_AKTIONEN,
	listeners: {
		activate: 'onActivateRefresh'
	},
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: SDBP.EnumMetadata.grid.ExternalIncentiveActionGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{externalIncentiveActionBrowseStore}'
			},
			plugins: {
				ptype: 'sdbpExternalUpdateButtonPlugin',
				externalUpdateButton: {
					bind: {
						behavior: '{ExternalIncentiveActionDataUpdateBehavior}'
					}
				}
			},
			features: [{
				ftype: 'bcRecordSummaryFeature',
				dock: 'top'
			}],
			columns: function () {
				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					externalIncentiveActionItemOTO = SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionItemOTOModel.metadata;

				var columns = [
					getCol({
						text: SDBP.i18n.text.AKTIONSJAHR,
						metadata: externalIncentiveActionItemOTO.year,
						format: BC.utils.NumberUtils.formats.NONE
					}),
					getCol({
						text: SDBP.i18n.text.AKTION,
						metadata: externalIncentiveActionItemOTO.actionCode
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSNAHME,
						metadata: externalIncentiveActionItemOTO.actionName
					}),
					getCol({
						text: SDBP.i18n.text.VON1,
						metadata: externalIncentiveActionItemOTO.validSince,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						}
					}),
					getCol({
						text: SDBP.i18n.text.BIS1,
						metadata: externalIncentiveActionItemOTO.validUntil,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						}
					}),
					getCol({
						text: SDBP.i18n.text.STATUS,
						metadata: externalIncentiveActionItemOTO.actionState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							matchFieldWidth: false,
						}
					}),
					getCol({
						text: SDBP.i18n.text.SACHKONTO,
						metadata: externalIncentiveActionItemOTO.accountName
					}),
					getCol({
						text: SDBP.i18n.text.BUDGETNAME,
						metadata: externalIncentiveActionItemOTO.budgetName
					})
				];
				columns.push({
					text: SDBP.i18n.text.IN_BEARBEITUNG,
					columns: [
						getCol({
							text: SDBP.i18n.text.ANZAL,
							metadata: externalIncentiveActionItemOTO.newApplicationCount,
							summaryType: 'record'
						}),
						getCol({
							text: SDBP.i18n.text.EURO,
							metadata: externalIncentiveActionItemOTO.newApplicationAmount,
							format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
							summaryType: 'record',
							summaryRenderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL_EURO)
						})
					]
				});
				columns.push({
					text: SDBP.i18n.text.GEBUCHT,
					columns: [
						getCol({
							text: SDBP.i18n.text.ANZAL,
							metadata: externalIncentiveActionItemOTO.bookedApplicationCount,
							summaryType: 'record'
						}),
						getCol({
							text: SDBP.i18n.text.EURO,
							metadata: externalIncentiveActionItemOTO.bookedApplicationAmount,
							format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
							summaryType: 'record',
							summaryRenderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL_EURO)
						})
					]
				});
				columns.push({
					text: SDBP.i18n.text.ABGERECHNET,
					columns: [
						getCol({
							text: SDBP.i18n.text.ANZAL,
							metadata: externalIncentiveActionItemOTO.exportedApplicationCount,
							summaryType: 'record'
						}),
						getCol({
							text: SDBP.i18n.text.EURO,
							metadata: externalIncentiveActionItemOTO.exportedApplicationAmount,
							format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
							summaryType: 'record',
							summaryRenderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL_EURO)
						})
					]
				});
				columns.push({
					text: SDBP.i18n.text.ABGELEHNT,
					columns: [
						getCol({
							text: SDBP.i18n.text.ANZAL,
							metadata: externalIncentiveActionItemOTO.declinedApplicationCount,
							summaryType: 'record'
						}),
						getCol({
							text: SDBP.i18n.text.EURO,
							metadata: externalIncentiveActionItemOTO.declinedApplicationAmount,
							format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
							summaryType: 'record',
							summaryRenderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL_EURO)
						})
					]
				});
				return columns;
			}
		}
	]
});
