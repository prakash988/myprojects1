/**
 * Protocol Base Condition Detail Tab
 *
 * @author bretislav.kindl
 * @since 14.04.2022
 */
Ext.define('PSAFS.view.protocol.condition.detail.ProtocolBaseConditionDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolBaseConditionDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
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
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel',
		'PSAFS.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionHistoryDialog',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionSubTab',
		'PSAFS.view.protocol.condition.detail.ProtocolBaseConditionDetailTabController',
		'PSAFS.view.protocol.condition.detail.ProtocolBaseConditionDetailTabViewModel',
		'PSAFS.view.protocol.condition.detail.protocolCreation.ProtocolBaseConditionProtocolCreationSubTab',
		'PSAFS.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab',
		'PSAFS.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab',
		'PSAFS.view.protocol.condition.protocolUpdate.ProtocolBaseConditionProtocolUpdateSubTab'
	],

	uses: [
		'PSAFS.view.protocol.condition.BaseConditionTemplateUploadDialog'
	],


	viewModel: { type: 'psafsProtocolBaseConditionDetailTabViewModel' },
	controller: 'psafsProtocolBaseConditionDetailTabController',

	lazyItems: [
		{
			xtype: 'psafsBaseConditionTemplateUploadDialog',
			lazyConfigName: 'baseConditionTemplateUploadDialog'
		},
		{ xtype: 'psafsProtocolBaseConditionHistoryDialog', lazyConfigName: 'baseConditionHistoryDialog' }
	],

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
			handler: 'onBaseConditionHistory',
			iconCls: 'fa fa-history',
			text: PSAFS.i18n.text.SHOW_HISTORY,
		}),
		'->',
		PSAFS.component.Button.createButtonSplit({
			text: PSAFS.i18n.text.protocol.condition.protocolBaseConditionDetail.button.SPLIT,
			handler: 'onSplitBtnClick',
			hidden: true,
			bind: {
				permissionLevel: '{protocolBaseConditionDetailData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolBaseConditionSplittingPermissionLevel.name + '}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDeleteBtnClick',
			hidden: true,
			bind: {
				permissionLevel: '{protocolBaseConditionDetailData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolBaseConditionDeletionPermissionLevel.name + '}'
			}
		}),
		BC.component.Button.createButtonEdit({
			text: PSAFS.i18n.text.UPLOAD_TEMPLATE_FOR_BASE_CONDITIONS,
			handler: 'onUploadTemplateClick',
			iconCls: 'fas fa-file-excel',
			hidden: true,
			bind: {
				permissionLevel: '{protocolBaseConditionDetailData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolBaseConditionDataUploadPermissionLevel.name + '}'
			}
		}),
		BC.component.Button.createButtonEdit({
			text: PSAFS.i18n.text.DOWNLOAD_TEMPLATE_FOR_BASE_CONDITIONS,
			handler: 'onDownloadTemplateClick',
			iconCls: 'fas fa-file-excel',
			hidden: true,
			bind: {
				permissionLevel: '{protocolBaseConditionDetailData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolBaseConditionTemplateGenerationPermissionLevel.name + '}'
			}
		})
	],

	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'protocolBaseConditionDetailData',
			plugins: [
				{
					ptype: 'psafsMarketMandantLogoPlugin',
					bindToRecordName: 'protocolBaseConditionDetailData'
				},
				{
					ptype: 'psafsOriginTypeLogoPlugin',
					bindToRecordName: 'protocolBaseConditionDetailData'
				}
			],
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			autoScroll: true,
			width: 1050,
			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				minWidth: 350,
				defaults: {
					width: 350,
					labelWidth: 130,
					labelStyle: 'line-height: 14px;',
				}
			},
			items: [
				{
					defaults: {
						labelWidth: 150,
					},
					flex: 1,
					margin: '0 10 0 0',
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.PROTOCOLBASECONDITIONCODE,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolBaseConditionCode
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.PROTOCOLBASECONDITIONNAME,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolBaseConditionName
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.PROTOCOLTYPE,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolTypeName
						},
						{
							xtype: 'fieldcontainer',
							hideEmptyLabel: true,
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.field.SCORINGGROUPNAME,
									metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.scoringGroupName,
									permissionLevel: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.scoringGroupNameFieldPermissionLevel,
									labelWidth: 150,
									width: 330
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.field.SCORINGLEVEL,
									metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.scoringLevel,
									permissionLevel: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.scoringLevelFieldPermissionLevel,
									labelWidth: 120,
									flex: 1
								}
							]
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.STATE,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.state,
							fieldStyle: 'font-weight: bold;',
							bind: {
								hidden: '{stateModificationVisibility}'
							}
						},
						{
							xtype: 'fieldcontainer',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.STATE,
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
									cls: 'lastGroupApproved',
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
					defaults: {
						labelWidth: 150,
					},
					flex: 1,
					margin: '0 10 0 0',
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.CREATEDBYUSERNAME,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.createdByUserName
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.CREATEDAT,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.createdAt
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.CHANGEDBYUSERNAME,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.changedByUserName
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.CHANGEDAT,
							metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.changedAt
						},
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'protocolBaseConditionDetailSlaveTabPanel',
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
					xtype: 'psafsProtocolBaseConditionSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolBaseConditionBaseDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsProtocolBaseConditionCarModelBrowseTab',
					tabPermissionName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolBaseConditionCarModelListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsProtocolBaseConditionOptionSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolBaseConditionOptionListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsProtocolBaseConditionProtocolCreationSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolCreationDescriptorListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsProtocolBaseConditionProtocolUpdateSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolMassModificationListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				}
			],
			bind: {
				tabPermissions: '{protocolBaseConditionDetailData}',
				defaultActiveTabPermissionName: '{defaultActiveTabPermissionName}'
			}
		}
	]
});