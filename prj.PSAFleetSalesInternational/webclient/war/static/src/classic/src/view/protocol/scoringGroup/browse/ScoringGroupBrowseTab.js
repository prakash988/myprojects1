/**
 * Scoring Group Browse Tab
 *
 * @author bretislav.kindl
 * @since 03.08.2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.browse.ScoringGroupBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsScoringGroupBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupItemOTOModel',
		'PSAFS.view.protocol.scoringGroup.browse.ScoringGroupBrowseTabController',
		'PSAFS.view.protocol.scoringGroup.browse.ScoringGroupBrowseTabModel'
	],


	viewModel: { type: 'psafsScoringGroupBrowseTabModel' },
	controller: /*  */ 'psafsScoringGroupBrowseTabController',

	title: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.TITLE,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	listeners: {
		activate: 'onActivateRefresh'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			reference: 'scoringGroupBrowseGrid',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}',
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.scoring.ScoringGroupBrowseViewOTOModel.metadata.scoringGroupListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonDetail({
						handler: 'onScoringGroupDetail',
						disabled: true,
						modeBehavior: undefined,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					BC.component.Button.createButtonNew({
						handler: 'onScoringGroupCreate',
						bind: {
							permissionLevel: '{scoringGroupCreationPermissionLevel}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onScoringGroupDetail'
			},

			flex: 1,
			scrollable: true,
			border: true,
			columns: function () {
				const m = PSAFS.modelGen.protocol.scoring.ScoringGroupItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: m.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'scoringGroup/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.SCORINGGROUPCODE,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.SCORINGGROUPCODE,
						metadata: m.scoringGroupCode,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.SCORINGGROUPNAME,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.SCORINGGROUPNAME,
						metadata: m.scoringGroupName,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.BRAND,
						tooltip: PSAFS.i18n.text.BRAND,
						metadata: m.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'scoringGroup/readAvailableFilterMandantList.json'
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.CARMODELSETNAME,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.CARMODELSETNAME,
						metadata: m.carModelSetCode,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.CARMODELSETNAME1,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.CARMODELSETNAME1,
						metadata: m.carModelSetName,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.PROTOCOLTYPECOUNT,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.PROTOCOLTYPECOUNT,
						metadata: m.protocolTypeCount,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.VALIDSINCE,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.VALIDSINCE,
						metadata: m.validSince,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.VALIDUNTIL,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.VALIDUNTIL,
						metadata: m.validUntil,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.AUTOMATICSCORINGALLOWED,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.AUTOMATICSCORINGALLOWED,
						metadata: m.automaticScoringAllowed,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.DEFAULTPROTOCOLVALIDITYTYPE,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.DEFAULTPROTOCOLVALIDITYTYPE,
						metadata: m.defaultProtocolValidityType,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.text.STATE,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.ScoringGroupBrowseTab.column.tooltip.STATE,
						metadata: m.state,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.LAST_CHANGE,
						tooltip: PSAFS.i18n.text.LAST_CHANGE,
						metadata: m.changedAt
					}),
					getCol({
						text: PSAFS.i18n.text.LAST_CHANGE_USER,
						tooltip: PSAFS.i18n.text.LAST_CHANGE_USER,
						metadata: m.changedByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.CREATE_DATE1,
						tooltip: PSAFS.i18n.text.CREATE_DATE1,
						metadata: m.createdAt
					}),
					getCol({
						text: PSAFS.i18n.text.CREATE_USER,
						tooltip: PSAFS.i18n.text.CREATE_USER,
						metadata: m.createdByUserName,
						cellTooltip: true
					}),
				]
			}
		}
	]
});