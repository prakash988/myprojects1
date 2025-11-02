/**
 * Planning Potenzialbasierte Tab
 *
 * @author marek.svoboda
 * @since 13.09.2021
 */
Ext.define('SDBP.view.planning.PlanningTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpPlanningTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'EXT.i18n',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.tree.Column',
		'SDBP.EnumMetadata',
		'SDBP.component.RadioGroup',
		'SDBP.component.TreePanel',
		'SDBP.component.main.MainSubMenu',
		'SDBP.i18n',
		'SDBP.modelGen.planning.volume.forecast.NewVolumeForecastPlanOTOModel',
		'SDBP.modelGen.planning.volume.forecast.VolumeForecastPlanDetailOTOModel',
		'SDBP.view.planning.PlanningTabController',
		'SDBP.view.planning.PlanningTabSubgrid',
		'SDBP.view.planning.PlanningTabViewModel'
	],

	uses: [
		'SDBP.modelGen.planning.common.MonthlyPlanningInstrumentItemOTOModel',
		'SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanOTOModel'
	],

	viewModel: { type: 'sdbpPlanningTabViewModel' },
	controller: /*  */ 'sdbpPlanningTabController',

	modeHolder: true,
	mode: BC.utils.BehaviorUtils.modes.view,

	title: SDBP.i18n.text.view.planning.PlanningTab.TITLE,

	listeners: {
		render: 'onRender'
	},

	layout: 'fit',

	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			text: SDBP.i18n.text.view.planning.PlanningTab.newButton.TITLE,
			handler: 'onNewYearClick',
			modeBehavior: null,
			bind: {
				behavior: '{planningYearCreationButtonBehavior}'
			}
		})
	],

	lazyItems: [
		{
			xtype: 'sdbpMainSubMenu',
			lazyConfigName: 'treepanelContextMenu',
			renderTo: document.body,
			items: [{
				text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.ANGLEGEN_INPUT_TEXT,
				indent: false,
				listeners: {
					click: 'onOpenCreateDialog'
				},
				bind: {
					hidden: '{contextMenuCreateButtonHidden}'
				}
			}, {
				text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.INPUT_UMBENENNEN_TEXT,
				indent: false,
				listeners: {
					click: 'onOpenEditDialog'
				},
				bind: {
					hidden: '{contextMenuEditButtonHidden}'
				}
			}, {
				text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.PLANUNG_ANLEGEN_TEXT,
				indent: false,
				listeners: {
					click: 'onOpenCreatePlanDialog'
				},
				bind: {
					hidden: '{contextMenuOpenCreatePotentialVolumePlanDialogButtonHidden}'
				}
			}, {
				text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.ADD_FAVORITES_TEXT,
				indent: false,
				listeners: {
					click: 'onAddFavoriteFromTree'
				},
				hidden: true,
				bind: {
					hidden: '{treeContextMenuAddFavoritesHidden}'
				}
			}, {
				text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.REMOVE_FAVORITES_TEXT,
				indent: false,
				listeners: {
					click: 'onRemoveFavoriteFromTree'
				},
				hidden: true,
				bind: {
					hidden: '{treeContextMenuRemoveFavoritesHidden}'
				}
			}
			]
		},
		{
			xtype: 'sdbpMainSubMenu',
			lazyConfigName: 'publishedPlanningContextMenu',
			renderTo: document.body,
			items: [
				{
					text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.ADD_FAVORITES_TEXT,
					indent: false,
					listeners: {
						click: 'onAddFavoriteFromPublishedPlanning'
					},
					hidden: true,
					bind: {
						hidden: '{publishedPlanningContextMenuAddFavoritesHidden}'
					}
				},
				{
					text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.REMOVE_FAVORITES_TEXT,
					indent: false,
					listeners: {
						click: 'onRemoveFavoriteFromPublishedPlanning'
					},
					hidden: true,
					bind: {
						hidden: '{publishedPlanningContextMenuRemoveFavoritesHidden}'
					}
				}
			]
		},
		{
			xtype: 'sdbpMainSubMenu',
			lazyConfigName: 'favouriteContextMenu',
			renderTo: document.body,
			items: [
				{
					text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.REMOVE_FAVORITES_TEXT,
					indent: false,
					listeners: {
						click: 'onRemoveFavoriteFromFavourites'
					},
					hidden: true,
					bind: {
						hidden: '{favouritesContextMenuRemoveFavoritesHidden}'
					}
				}
			]
		},
		{
			xtype: 'sdbpMainSubMenu',
			lazyConfigName: 'historyContextMenu',
			renderTo: document.body,
			items: [{
				text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.ADD_FAVORITES_TEXT,
				indent: false,
				listeners: {
					click: 'onAddFavoriteFromHistory'
				},
				hidden: true,
				bind: {
					hidden: '{historyContextMenuAddFavoritesHidden}'
				}
			},
				{
					text: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.REMOVE_FAVORITES_TEXT,
					indent: false,
					listeners: {
						click: 'onRemoveFavoriteFromHistory'
					},
					hidden: true,
					bind: {
						hidden: '{historyContextMenuRemoveFavoritesHidden}'
					}
				}
			]
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'planningInstrumentDialog',
			modeHolder: true,
			modal: true,
			closable: false,
			closeAction: 'hide',
			width: 350,
			bind: {
				mode: '{dialogMode}',
				title: '{dialogTitle}'
			},
			form: {
				items: [{
					xtype: 'bcTextField',
					metadata: SDBP.modelGen.planning.common.MonthlyPlanningInstrumentItemOTOModel.metadata.name,
					fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.PLANNING_INSTRUMENT_NAME,
					labelAlign: 'top',
					allowBlank: false,
					width: 273,
					bind: {
						value: '{inputName}'
					}
				}],
				buttons: [
					BC.component.Button.createButtonSave({
						handler: 'onCreatePlanningInstrument',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly,
						formBind: true
					}), BC.component.Button.createButtonSave({
						handler: 'onEditPlanningInstrument',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly,
						formBind: true
					}), BC.component.Button.createButtonClose({
						handler: 'onCloseDialog',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				]
			}

		}, {
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'potentialVolumePlanCreationDialog',
			modal: true,
			closable: false,
			closeAction: 'hide',
			width: 350,
			title: SDBP.i18n.text.view.planning.PlanningTab.potentialVolumeDialog.TITLE,
			form: {
				bindToRecord: 'potentialVolumePlanCreationData',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					labelAlign: 'top',
				},
				buttons: [
					BC.component.Button.createButtonSave({
						handler: 'onPotentialVolumePlanCreationSave',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
						formBind: true
					}), BC.component.Button.createButtonClose({
						handler: 'onClosePotentialVolumePlanCreationDialog',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],
				items: [

					{
						xtype: 'sdbpRadioGroup',
						metadata: SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanOTOModel.metadata.dataSourceType,
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.potentialVolumeDialog.dataSourceType.LABEL,
						dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
						layout: 'vbox',
						bind: {
							availableData: '{potentialVolumePlanCreationData.availableDataSourceTypeList}',
							radioValue: '{potentialVolumePlanCreationData.dataSourceType}',
						},
						defaults: {
							defaultBindProperty: null
						}
					},
					{
						xtype: 'bcRadioGroup',
						metadata: SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanOTOModel.metadata.creationType,
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.potentialVolumeDialog.creationSourceType.LABEL,
						labelSeparator: '?',
						layout: 'vbox',
						defaults: {
							cls: 'radioBackgroundStyle',
							defaultBindProperty: null
						},
						items: [
							{
								boxLabel: SDBP.i18n.text.view.planning.PlanningTab.potentialVolumeDialog.creationSourceType.New.LABEL,
								inputValue: SDBP.EnumMetadata.planning.volume.potential.PotentialVolumeCreationType.constants.NEW.name
							}, {
								boxLabel: SDBP.i18n.text.view.planning.PlanningTab.potentialVolumeDialog.creationSourceType.Copy.LABEL,
								inputValue: SDBP.EnumMetadata.planning.volume.potential.PotentialVolumeCreationType.constants.COPY.name
							}
						]
					},
					{
						xtype: 'bcKeyValueCombo',
						metadata: SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanOTOModel.metadata.sourcePotentialVolumePlan,
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.potentialVolumeDialog.sourcePotentialVolumePlan.LABEL,
						defaultBindProperty: 'selection',
						allowBlank: false,
						editable: false,
						forceSelection: true,
						bind: {
							store: '{sourcePotentialVolumePlanComboStore}',
							disabled: '{sourcePotentialVolumePlanComboDisabled}'
						}
					}
				]
			}
		}, {
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'forecastVolumePlanCreationDialog',
			modal: true,
			closable: false,
			closeAction: 'hide',
			width: 400,
			title: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumeDialog.TITLE,
			form: {
				bindToRecord: 'forecastVolumePlanCreationData',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					labelAlign: 'top',
				},
				buttons: [
					BC.component.Button.createButtonSave({
						handler: 'onForecastVolumePlanCreationSave',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
						formBind: true
					}), BC.component.Button.createButtonClose({
						handler: 'onCloseForecastVolumePlanCreationDialog',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],
				items: [
					{
						xtype: 'sdbpRadioGroup',
						metadata: SDBP.modelGen.planning.volume.forecast.NewVolumeForecastPlanOTOModel.metadata.dataSourceType,
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumeDialog.DATASOURCETYPE,
						dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
						layout: 'vbox',
						bind: {
							availableData: '{forecastVolumePlanCreationData.availableDataSourceTypeList}',
							radioValue: '{forecastVolumePlanCreationData.dataSourceType}',
						},
						defaults: {
							defaultBindProperty: null
						},
						listeners: {
							change: 'onForecastVolumeDataSourceChange'
						}
					},
					{
						xtype: 'fieldcontainer',
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumeDialog.DOCUMENT_CONTAINER,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							margin: '0 0 10 10',
						},
						items: [
							{
								xtype: 'bcFileUploadField',
								fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumeDialog.DOCUMENT,
								metadata: SDBP.modelGen.planning.volume.forecast.NewVolumeForecastPlanOTOModel.metadata.document,
								reference: 'forecastVolumePlanCreationDialogFileUploadField',
								downloadAllowed: true,
								allowBlank: false,
								fileField: {
									emptyText: BC.i18n.text.common.msg.noAttachedDocument.TEXT
								},
								bind: {
									value: '{forecastVolumePlanCreationData.document}',
								},
								listeners: {
									download: 'downloadDocument'
								}
							},
							BC.component.Button.createButtonExport({
								text: SDBP.i18n.text.EXCEL_VORLAGE,
								handler: 'onVolumeForecastPlanTemplateExport',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
							}),
							{
								xtype: 'bcTextArea',
								labelAlign: 'top',
								fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumeDialog.DESCRIPTION,
								metadata: SDBP.modelGen.planning.volume.forecast.NewVolumeForecastPlanOTOModel.metadata.description
							}
						]
					}
				]
			}
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'forecastVolumePlanDetailDialog',
			modal: true,
			closable: false,
			closeAction: 'hide',
			width: 400,
			title: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.TITLE,
			form: {
				bindToRecord: 'forecastVolumePlanDetailData',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				buttons: [
					BC.component.Button.createButtonReport({
						handler: 'onPublishVolumeForecastPlan',
						text: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.publishButton.TEXT,
						modeBehavior: null,
						bind: {
							behavior: '{onVolumeForecastPlanPublishingButtonBehavior}'
						}
					}),
					BC.component.Button.createButtonExport({
						handler: 'onForecastPlanDataExport',
						modeBehavior: null,
						bind: {
							behavior: '{onVolumeForecastPlanDataExportButtonBehavior}'
						}
					}), BC.component.Button.createButtonClose({
						handler: 'onCloseForecastVolumePlanDetailDialog',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],
				defaults: {
					xtype: 'bcDisplayField',
				},
				items: [
					{
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.PLANNAME,
						metadata: SDBP.modelGen.planning.volume.forecast.VolumeForecastPlanDetailOTOModel.metadata.planName
					},
					{
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.CREATEDAT,
						metadata: SDBP.modelGen.planning.volume.forecast.VolumeForecastPlanDetailOTOModel.metadata.createdAt
					},
					{
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.CREATEDBYUSERNAME,
						metadata: SDBP.modelGen.planning.volume.forecast.VolumeForecastPlanDetailOTOModel.metadata.createdByUserName
					},
					{
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.PUBLISHEDAT,
						metadata: SDBP.modelGen.planning.volume.forecast.VolumeForecastPlanDetailOTOModel.metadata.publishedAt
					},
					{
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.PUBLISHEDBYUSERNAME,
						metadata: SDBP.modelGen.planning.volume.forecast.VolumeForecastPlanDetailOTOModel.metadata.publishedByUserName
					},
					{
						xtype: 'bcTextArea',
						fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.forecastVolumePlanDetailDialog.DESCRIPTION,
						metadata: SDBP.modelGen.planning.volume.forecast.VolumeForecastPlanDetailOTOModel.metadata.description,
						disabled: true
					}
				]
			}
		}],
	items: [
		{
			xtype: 'container',
			margin: '15 0 0 10',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'sdbpTreePanel',
					displayField: 'name',
					scrollable: 'y',
					padding: 10,
					//width: 100,
					flex: 0.6,
					rootVisible: false,
					bodyBorder: false,
					border: false,
					bind: {
						store: '{treepanelStore}',
						selection: '{selectedTreeRecord}'
					},
					columns: [{
						xtype: 'treecolumn',
						dataIndex: 'name',
						flex: 1,
						renderer: 'treeItemRenderer'
					}
					],
					listeners: {
						itemexpand: 'onItemExpand',
						itemcollapse: 'onItemCollapse',
						cellcontextmenu: 'onTreePanelContextMenu',
						celldblclick: 'onTreeCellDoubleClick'
					}
				},
				{
					xtype: 'container',
					flex: 0.4,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					padding: 10,
					defaults: {
						xtype: 'sdbpPlanningTabSubgrid',
						//border: 1,
						margin: '0 0 10 0',
						height: 200,
						width: 100,
					},
					items: [
						{
							title: SDBP.i18n.text.view.planning.PlanningTab.contextMenu.publishedPlanningPanel.TITLE,
							listeners: {
								cellcontextmenu: 'onPublishedPlanningContextMenu'
							},
							bind: {
								store: '{publishedPlanningStore}',
								selection: '{selectedPublishedPlanningRecord}'
							}
						},
						{
							title: SDBP.i18n.text.view.planning.PlanningTab.favoritenPanel.TITLE,
							listeners: {
								cellcontextmenu: 'onFavouriteContextMenu'
							},
							bind: {
								store: '{favouritesStore}',
								selection: '{selectedFavouriteRecord}'
							}
						}, {
							title: SDBP.i18n.text.view.planning.PlanningTab.zuletztVerwendetPanel.TITLE,
							listeners: {
								cellcontextmenu: 'onHistoryContextMenu'
							},
							bind: {
								store: '{historyStore}',
								selection: '{selectedHistoryRecord}'
							}
						}
					]
				}
			]
		}
	]
});