/**
 * Mass Operation Detail Tab
 *
 * @author ilja.meleskevic
 * @since 06/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.MassOperationDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsMassOperationDetailTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.TransactionSelectionGridPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.grid.column.Check',
		'Ext.grid.column.Widget',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.tip.ToolTip',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.massUpdate.MassUpdateProcessInfo',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationActionPermissionsOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel',
		'PSAFS.utils.MandantUtils',
		'PSAFS.view.protocol.massOperation.detail.MassOperationDetailTabController',
		'PSAFS.view.protocol.massOperation.detail.MassOperationDetailTabViewModel'
	],

	viewModel: { type: 'psafsMassOperationDetailTabViewModel' },
	controller: /*  */ 'psafsMassOperationDetailTabController',

	/**
	 * @event datachanged
	 */

	bind: {
		title: '{protocolMassModificationDetailData.operationName}'
	},
	listeners: {
		render: 'onRender',
		beforeclose: 'onBeforeClose'
	},

	dockedItems: [
		{
			xtype: 'bcFormPanel',
			cls: PSAFS.utils.MandantUtils.getMandantUI('header-container-', BC.userContext),
			bindToRecord: 'protocolMassModificationDetailData',
			markEditableFields: true,
			modeHolder: true,
			bind: {
				mode: '{headerMode}'
			},

			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			style: {
				backgroundColor: 'white'
			},
			autoScroll: true,
			items: [
				{
					xtype: 'psafsHeaderContainer',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					autoScroll: true,
					width: '100%',
					height: 180,

					// plugins: [
					// 	{
					// 		ptype: 'psafsOriginTypeLogoPlugin',
					// 		bindToRecordName: 'protocolMassModificationDetailData'
					// 	},
					// 	{
					// 		ptype: 'psafsMarketMandantLogoPlugin',
					// 		bindToRecordName: 'protocolMassModificationDetailData'
					// 	}
					// ],

					items: [
						{
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'top'
							},

							width: 250,
							margin: '0 0 0 20',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
							bind: {
								behavior: '{recalculateBtnBehavior}'
							},
							items: [
								{
									xtype: 'button',
									text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.recalculateBtn.TEXT,
									tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.recalculateBtn.TOOLTIP,
									handler: 'handleProtocolMassModification',
									highlight: true,
								},
								{
									xtype: 'box',
									margin: '0 0 0 10',
									listeners: {
										afterRender: function (component) {
											component.setHtml('<i></i>');
											component.addCls('psafs-protocol-massoperation-detail-recalculateBtn-infoText');
											Ext.create('Ext.tip.ToolTip', {
												target: component.getEl(),
												html: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.recalculateBtn.INFOTEXT,
											});
										}
									}
								}

							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							margin: '0 0 0 20',
							width: 100,
							items: [
								{
									xtype: 'psafsMassUpdateProcessInfo',
									fontSize: '50px',
									bind: {
										processInfo: '{processInfo}',
										protocolMassOperationId: '{protocolMassOperationId}',
										tContext: '{tContext}'
									}
								}
							]
						},
						{ flex: 2 },
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							width: 300,
							margin: '0 10 0 0',
							defaults: {
								labelWidth: 200,
								xtype: 'bcDisplayField',
							},
							items: [
								{
									fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.label.column.CREATEDAT,
									metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.createdAt,
								},
								{
									fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.label.column.CREATEDBYUSERNAME,
									metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.createdByUserName,
								},
								{
									fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.label.column.CHANGEDAT,
									metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.changedAt,
								},
								{
									fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.label.column.CHANGEDBYUSERNAME,
									metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.changedByUserName,
								},
								{
									fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.label.column.EXECUTEDAT,
									metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.executedAt,
								},
								{
									fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.header.label.column.EXECUTEDBYUSERNAME,
									metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.executedByUserName,
								},

							]
						},
					],
				}
			]
		},

	],

	bbar: [
		'->',
		PSAFS.component.Button.createButtonDelete({
			text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.ONDELETEBTN,
			handler: 'onDeleteBtn',
			bind: {
				permissionLevel: '{actionPermissions.protocolMassOperationDeletionPermissionLevel}'
			},
			highlight: true
		}),
		'-'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassModificationCarModelGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorBrowseViewOTOModel.metadata.protocolModificationDescriptorListExportPermissionLevel.name
			},

			pagingConfig: {
				buttons: [],
				prependButtons: true
			},

			plugins: [
				{
					ptype: 'psafsGridToolboxPlugin',
					tools: [
						{
							xtype: 'tbseparator',
							bind: {
								hidden: '{toolbarSeparator1Hidden}'
							}
						},
						PSAFS.component.Button.createButtonNew({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.ADDPROTOCOLS,
							listeners: {
								click: 'onAddProtocolsBtn'
							},
							bind: {
								permissionLevel: '{actionPermissions.protocolModificationDescriptorsCreationPermissionLevel}'
							},
							highlight: true
						}),
						{
							xtype: 'tbseparator',
							bind: {
								hidden: '{toolbarSeparator2Hidden}'
							}
						},
					]
				},
				{
					ptype: 'bcTransactionSelectionGridPlugin',
					id: 'massOperationDetailTabSelectionGridPlugin',
					permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationActionPermissionsOTOModel.metadata.protocolModificationDescriptorSelectionModificationPermissionLevel.name,
					checkColumnDataIndex: PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata.isSelected.name,
					extraParamsName: 'transactionSelectionExtraParams',
					urlStartTransaction: 'massOperation/startProtocolModificationDescriptorTransaction.json',
					// emptyFn to fulfill this property
					urlCloseTransaction: 'massOperation/closeProtocolModificationDescriptorTransaction.json',
					urlSelect: 'massOperation/selectProtocolModificationDescriptor.json',
					urlDeselect: 'massOperation/deselectProtocolModificationDescriptor.json',
					urlSelectAll: 'massOperation/readSelectAllProtocolModificationDescriptors.json',
					urlDeselectAll: 'massOperation/readDeselectAllProtocolModificationDescriptors.json',
					urlInvertSelection: 'massOperation/readInvertProtocolModificationDescriptorSelection.json',
					idPropertyName: 'protocolModificationDescriptorId',
					targetForRefresh: 'store',
					selectAllButton: PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.SELECTALL,
						highlight: true
					}),
					deselectAllButton: PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.SELECTNONE,
						highlight: true
					}),
					addMenuSeparatorAtEnd: false
				},
				{
					ptype: 'psafsGridToolboxPlugin',
					tools: [
						PSAFS.component.Button.createButtonDelete({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.REMOVESELECTED,
							handler: 'onRemoveSelectedBtn',
							bind: {
								behavior: '{removeSelectedProtocolsBtnBehavior}'
							},
							highlight: true
						}),
						{
							xtype: 'tbseparator',
							bind: {
								hidden: '{toolbarSeparator3Hidden}'
							}
						},
						PSAFS.component.Button.createButtonEdit({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.UPDATERULES,
							handler: 'onUpdateRulesBtn',
							bind: {
								permissionLevel: '{actionPermissions.protocolMassModificationCarModelListViewingPermissionLevel}'
							},
							highlight: true
						}),
						PSAFS.component.Button.createButtonNew({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.INTERNALCOMMENT,
							handler: 'onInternalCommentBtn',
							bind: {
								permissionLevel: '{actionPermissions.protocolMassModificationInternalCommentViewingPermissionLevel}'
							},
							highlight: true
						}),
						{
							xtype: 'tbseparator',
							bind: {
								hidden: '{toolbarSeparator4Hidden}'
							}
						},
						PSAFS.component.Button.createButtonOk({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.READY4EXECUTION,
							handler: 'onReady4ExecutionBtn',
							bind: {
								permissionLevel: '{actionPermissions.protocolMassOperationAsReadyForExecutionMarkingPermissionLevel}'
							},
							highlight: true
						}),
						{
							xtype: 'tbseparator',
							bind: {
								hidden: '{toolbarSeparator5Hidden}'
							}
						},
						PSAFS.component.Button.createButtonOk({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.REOPEN4EDITING,
							handler: 'onReopen4EditingBtn',
							bind: {
								permissionLevel: '{actionPermissions.protocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel}'
							},
							highlight: true
						}),
						PSAFS.component.Button.createButtonOk({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.EXECUTEUPDATEPROCESS,
							handler: 'onExecuteUpdateProcess',
							bind: {
								permissionLevel: '{actionPermissions.protocolMassOperationExecutionPermissionLevel}'
							},
							highlight: true
						}),
						{
							xtype: 'tbseparator',
							bind: {
								hidden: '{toolbarSeparator6Hidden}'
							}
						},
						PSAFS.component.Button.createButtonDelete({
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.button.CANCELSCHEDULING,
							handler: 'onCancelSchedulingBtn',
							bind: {
								permissionLevel: '{actionPermissions.scheduledProtocolMassOperationExecutionCancelingPermissionLevel}'
							},
							highlight: true
						})
					]
				},
			],
			flex: 1,
			scrollable: true,
			border: true,
			enableLocking: true,
			columns: function () {
				const m = PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						xtype: 'checkcolumn',
						metadata: m.isSelected,
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isSelected.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isSelected.TOOLTIP,
						locked: true,
						sortable: false,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					PSAFS.component.grid.ColumnFactory.marketFilterColumn(m.marketName, 'massOperation/readAvailableFilterMarketNameList.json'),
					PSAFS.component.grid.ColumnFactory.brandFilterColumn(m.mandant, 'massOperation/readAvailableFilterMandantList.json'),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.customerNationalIdent.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.customerNationalIdent.TOOLTIP,
						metadata: m.customerNationalIdent,
						locked: true,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.customerLegalName.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.customerLegalName.TOOLTIP,
						metadata: m.customerLegalName,
						locked: true,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolId.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolId.TOOLTIP,
						metadata: m.protocolCode,
						locked: true,
						cellTooltip: true,
						renderer: function (value, metadata, record) {
							return BC.utils.LinkUtils.generateLink(value, function () {
								PSAFS.MainTabPanel.openProtocolDetailTab(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata.protocolId.name));
							});
						}
					}),
					getCol({
						xtype: 'widgetcolumn',
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isCarModelOverlapping.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isCarModelOverlapping.TOOLTIP,
						metadata: m.isCarModelOverlapping,
						locked: true,
						width: 150,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: false,
						widget: {
							xtype: 'button',
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.widgetcolumn.isCarModelOverlapping.button.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.widgetcolumn.isCarModelOverlapping.button.TOOLTIP,
							// iconCls: 'bc-button-detailGrid-detail-icon',
							handler: 'handleCarModelOverlappingList',
							defaultBindProperty: null,
							style: {
								padding: '0px 5px'
							}
						},
						onWidgetAttach: function (column, widget, record) {
							const showButton = record.getData().isCarModelOverlapping,
								buttonText = widget.getInitialConfig().text;
							widget.setText(buttonText);
							/* HPTASK use permission */
							//widget.setBehavior(column.view.lookupViewModel().get('actionPermissions.protocolModificationDescriptorCarModelListViewingPermissionLevel'));
							widget.setHeight(24);
							widget.setHidden(!showButton);
						}
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.dataConsistencyState.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.dataConsistencyState.TOOLTIP,
						metadata: m.dataConsistencyState,
						locked: true,
						cellTooltip: true,
						renderer: 'dataConsistencyStateRenderer'
					}),
					getCol({
						xtype: 'widgetcolumn',
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.widgetcolumn.message.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.widgetcolumn.message.TOOLTIP,
						metadata: m.message,
						locked: true,
						width: 150,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: false,
						widget: {
							xtype: 'button',
							text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.widgetcolumn.message.button.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.widgetcolumn.message.button.TOOLTIP,
							handler: 'handleStatusMessageList',
							defaultBindProperty: null,
							style: {
								padding: '0px 5px'
							}
						},
						onWidgetAttach: function (column, widget, record) {
							const showButton = record.getData().message,
								buttonText = widget.getInitialConfig().text;
							widget.setText(buttonText);
							widget.setHeight(24);
							widget.setHidden(!showButton);
						}
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.executionState.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.executionState.TOOLTIP,
						metadata: m.executionState,
						locked: true,
						cellTooltip: true,
						renderer: 'executionStateRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.promoCodes.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.promoCodes.TOOLTIP,
						metadata: m.promoCodes,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.validSince.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.validSince.TOOLTIP,
						metadata: m.validSince,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.validUntil.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.validUntil.TOOLTIP,
						metadata: m.validUntil,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolState.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolState.TOOLTIP,
						metadata: m.protocolState,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolSalesType.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolSalesType.TOOLTIP,
						metadata: m.protocolSalesType,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolLevel.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolLevel.TOOLTIP,
						metadata: m.protocolLevel,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolTypeName.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolTypeName.TOOLTIP,
						metadata: m.protocolTypeName,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.addedAt.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.addedAt.TOOLTIP,
						metadata: m.addedAt,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.addedAt.TEXT1,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.addedAt.TOOLTIP1,
						metadata: m.addedByUserName,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolValidityChangeType.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.protocolValidityChangeType.TOOLTIP,
						metadata: m.protocolValidityChangeType,
						cellTooltip: true,
						renderer: 'protocolValidityChangeTypeRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isFinancialApproval.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isFinancialApproval.TOOLTIP,
						metadata: m.isFinancialApproval,
						cellTooltip: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isProfitabilityStudy.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.isProfitabilityStudy.TOOLTIP,
						metadata: m.isProfitabilityStudy,
						cellTooltip: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.estimatedRbcvPercentage.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTab.column.estimatedRbcvPercentage.TOOLTIP,
						metadata: m.estimatedRbcvPercentage,
						cellTooltip: true,
						format: BC.utils.NumberUtils.formats.INTEGER_PERCENT,
					}),
				]
			}
		}
	]
});