/**
 * Scoring Group Detail Tab
 *
 * @author bretislav.kindl
 * @since 04.08.2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.ScoringGroupDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsScoringGroupDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.CommonUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.plugin.MarketMandantLogoPlugin',
		'PSAFS.component.plugin.OriginTypeLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel',
		'PSAFS.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController',
		'PSAFS.view.protocol.scoringGroup.detail.ScoringGroupDetailTabViewModel',
		'PSAFS.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTab'
	],


	viewModel: { type: 'psafsScoringGroupDetailTabViewModel' },
	controller: /*  */ 'psafsScoringGroupDetailTabController',

	title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.TITLE,

	bind: {
		title: '{detailTitle}'
	},

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	bbar: [
		PSAFS.component.Button.createButtonDetail({
			handler: 'onScoringGroupHistory',
			iconCls: 'fa fa-history',
			text: PSAFS.i18n.text.SHOW_HISTORY,
		}),
		'->',
		PSAFS.component.Button.createButtonDelete({
			handler:  'onScoringGroupBaseConditionDelete'
		}),
	],
	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'scoringGroupDetailData',
			bodyStyle: 'background-color: #f1f1f1;',
			scrollable: true,
			plugins: [
				{
					ptype: 'psafsMarketMandantLogoPlugin',
					bindToRecordName: 'scoringGroupDetailData'
				},
				{
					ptype: 'psafsOriginTypeLogoPlugin',
					bindToRecordName: 'scoringGroupDetailData'
				}
			],
			layout: {
				type: 'hbox',
				align: 'stretch'
			},

			width: '100%',

			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				minWidth: 220
			},
			items: [
				{
					minWidth: 250,
					flex: 1,
					margin: '0 10 0 0',
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 200,
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.SCORINGGROUPCODE,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.scoringGroupCode,
						},
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.SCORINGGROUPNAME,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.scoringGroupName,
						},
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.MANDANT,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.mandant,
							renderer: BC.utils.CommonUtils.keyValueItemRenderer()
						},
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.CARMODELSETNAME,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.carModelSetName,
						},
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.STATE,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.state,
							fieldStyle: 'font-weight: bold;',
							bind: {
								hidden: '{stateModificationVisibility}'
							}
						},
						{
							xtype: 'fieldcontainer',
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.STATE,
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							height: 28,
							padding: '0 0 8 0',
							bind: {
								hidden: '{!stateModificationVisibility}'
							},
							hidden: true,
							items: [
								{
									xtype: 'button',
									reference: 'statusButton',
									cls: 'protocolRequestStateOrangeCls',
									formLine: true,
									bind: {
										text: '{stateButtonText}',
										tooltip: '{stateButtonText}',
									},
									handler: 'stateButtonClick'
								}
							]
						}
					]
				},
				{
					flex: 1,
					margin: '0 10 0 0',
					defaults: {
						xtype: 'bcDisplayField',
						minWidth: 220,
						labelWidth: 150,
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.CREATEDBYUSERNAME,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.createdByUserName,
						},
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.CREATEDAT,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.createdAt,
						},
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.CHANGEDBYUSERNAME,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.changedByUserName,
						},
						{
							fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.header.label.CHANGEDAT,
							metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.changedAt,
						}
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'scoringGroupDetailSlaveTabPanel',
			modalTabModification: true,

			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],

			listeners: {
				activetabmodechange: 'onSubTabModeChange'
			},

			flex: 1,
			tabItems: [
				{
					xtype: 'psafsScoringGroupBaseDataSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.viewScoringGroupBaseDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsScoringGroupDiscountsSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.viewScoringGroupCarModelListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},

			],

			bind: {
				tabPermissions: '{scoringGroupDetailData}',
				defaultActiveTabPermissionName: '{defaultActiveTab}'
			}

		}
	]
});