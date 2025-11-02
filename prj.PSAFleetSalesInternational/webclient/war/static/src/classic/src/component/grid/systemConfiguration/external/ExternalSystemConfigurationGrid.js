/**
 * External System Configuration Grid
 *
 * @author mariia.myhulia
 * @since 08.11.2022
 */

Ext.define('PSAFS.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsExternalSystemConfigurationGrid',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.component.grid.systemConfiguration.external.ExternalSystemConfigurationGridController',
		'PSAFS.component.grid.systemConfiguration.external.ExternalSystemConfigurationGridModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.system.ExternalSystemConfigurationBrowseViewOTOModel',
		'PSAFS.modelGen.admin.system.ExternalSystemConfigurationItemOTOModel'
	],


	viewModel: { type: 'psafsExternalSystemConfigurationGridModel' },
	controller: /*  */ 'psafsExternalSystemConfigurationGridController',

	gridConfig: PSAFS.EnumMetadata.grid.ExternalSystemConfigurationGridViewType.constants.DEFAULT.name,

	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}'
	},
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.admin.system.ExternalSystemConfigurationBrowseViewOTOModel.metadata.externalSystemConfigurationListExportPermissionLevel.name,
	},

	pagingConfig: {
		buttons: [
			PSAFS.component.Button.createButtonDetail({
				handler: 'onDetailClick',
				bind: {
					disabled: '{!selectedRecord}'
				}
			})
		],
		prependButtons: true,
	},
	listeners: {
		itemdblclick: 'onItemdblclick',
	},
	columns: function () {
		const m = PSAFS.modelGen.admin.system.ExternalSystemConfigurationItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;
		return [
			getCol({
				text: PSAFS.i18n.text.MARKET,
				metadata: m.marketName,
				filter: {
					xtype: 'bcKeyValueCombo',
					operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
					store: {
						type: 'bcKeyValueStore',
						url: 'systemConfiguration/readAvailableFilterMarketNameList.json',
						addEmptyValue: true
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.BRAND,
				metadata: m.mandant,
				filter: {
					xtype: 'bcMandantColumnFilter',
					storeLoadUrl: 'systemConfiguration/readAvailableFilterMandantList.json'
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALSYSTEMNAME,
				metadata: m.externalSystemName,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALMARKETCODE,
				metadata: m.externalMarketCode,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALMANDANTCODE,
				metadata: m.externalMandantCode,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALMANDANTSUBSIDIARYCODE,
				metadata: m.externalMandantSubsidiaryCode,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALSYSTEMSUPPORTED,
				metadata: m.externalSystemSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.IMPORTSUPPORTED,
				metadata: m.importSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXPORTSUPPORTED,
				metadata: m.exportSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXPORTPROCESSINGSUPPORTED,
				metadata: m.exportProcessingSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXPORTFILENAMEPATTERN,
				metadata: m.exportFileNamePattern,
			}),
		]

	}
});