/**
 * Protocol Request Sub Tab
 *
 * @author priyanka.khatawate
 * @since 19-11-2020
 */
Ext.define('PSAFS.view.protocol.detail.request.ProtocolRequestSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolRequestSubTab',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.form.field.Display',
		'Ext.layout.container.Form',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.protocol.ProtocolCarModelDialog',
		'PSAFS.i18n',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeDetailOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestDealerInfoOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel',
		'PSAFS.view.protocol.detail.request.ProtocolRequestSubTabController',
		'PSAFS.view.protocol.detail.request.ProtocolRequestSubTabViewModel',
		'PSAFS.view.protocol.detail.request.ProtocolRequestSubTabViewModel',
		'PSAFS.view.protocol.detail.request.dialog.DiscountLineDialog',
		'PSAFS.view.protocol.detail.request.dialog.ModifyRequestDialog',
		'PSAFS.view.protocol.detail.request.dialog.SaveChangeRequestDialog',
		'PSAFS.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTab',
		'PSAFS.view.protocol.detail.request.subTabs.profitabilityStudyData.ProfitabilityStudyDataSubTab',
		'PSAFS.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab'
	],

	uses: [
		'PSAFS.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab'
	],


	controller: /* */  'psafsProtocolRequestSubTabController',
	viewModel: { type: 'psafsProtocolRequestSubTabViewModel' },

	/**
	 * @event datachanged
	 * @param {string} arg nextStep -> subTab permissionName
	 */

	listeners: {
		render: 'onRefresh',
	},

	scrollable: true,
	modeHolder: true,

	tbar: [
		PSAFS.component.Button.createButtonDelete({
			text: PSAFS.i18n.text.protocol.request.button.text.DELETE_REQUEST,
			handler: 'onProtocolRequestDelete',
			hidden: true,
			bind: {
				permissionLevel: '{protocolRequestData.' + PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolRequestDeletionPermissionLevel.name + '}'
			}
		}),

	],

	lazyItems: [
		{
			xtype: "psafsModifyRequestDialog",
			lazyConfigName: 'modifyRequestDialog',
			listeners: {
				'datachanged': 'onRefresh',
				'protocolrequestchanged': 'onProtocolRequestChanged'
			}
		},
		{
			xtype: 'psafsSaveChangeRequestDialog',
			lazyConfigName: 'saveChangeRequestDialog',
		}
	],

	width: '100%',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'protocolRequestData',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			height: 200,
			width: '100%',
			items: [
				{
					xtype: 'component',
					height: 20,
					html: '<strong>' + PSAFS.i18n.text.DISCOUNT_CONDITIONS1 + '</strong>',
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					defaults: {
						height: 150,
					},
					scrollable: true,
					items: [
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.ACCORDING_TO_DISCOUNT_REQUEST,
							flex: 1,
							minWidth: 380,
							layout: {
								type: 'hbox',
							},
							defaults: {
								xtype: 'container',
								layout: 'form',
								flex: 1,
								defaults: {
									xtype: 'bcDisplayField',
									labelWidth: 0,
									hideLabel: true,
									tooltip: true
								}
							},
							items: [
								{
									margin: '0 10 0 0',
									//minWidth: 160,
									items: [
										{
											fieldLabel: PSAFS.i18n.text.REQUEST_ID,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolRequestCode
										},
										{
											fieldLabel: PSAFS.i18n.text.REQUESTED_BY,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.createdByUserName
										},
										{
											value: PSAFS.i18n.text.view.protocol.detail.request.ProtocolRequestSubTab.FINANCINGMODENAME

										},
										{
											value: PSAFS.i18n.text.view.protocol.detail.request.ProtocolRequestSubTab.FINANCINGTYPE

										},
										{
											fieldLabel: PSAFS.i18n.text.REQUEST,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.createdAt
										}
									]
								},
								{
									items: [
										{
											fieldLabel: PSAFS.i18n.text.TYPE_OF_REQUEST,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolRequestType
										},

										{
											fieldLabel: PSAFS.i18n.text.CHANGE_USER,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.changedByUserName
										},
										{
											bind: {
												value: '{protocolRequestData.protocolRequestFinancingData.financingModeName}'
											}
										},
										{
											xtype: 'bcComboBox',
											reference: 'protocolFinancingTypeCombo',
											defaultBindProperty: 'selection',
											bind: {
												store: '{protocolFinancingTypeStore}',
												value: '{protocolRequestData.protocolRequestFinancingData.protocolFinancingType}',
												permissionLevel: '{protocolRequestData.protocolRequestFinancingData.protocolRequestFinancingTypeModificationPermissionLevel}'
											},
											listeners: {
												select: 'onProtocolFinancingTypeSelect'
											},
										},
										{
											fieldLabel: PSAFS.i18n.text.CHANGE_DATE,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.changedAt
										}
									]
								}
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.RELATED_BASE_CONDITION,
							flex: 1,
							minWidth: 200,
							margin: '0 12',
							layout: 'vbox',
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 0,
								hideLabel: true,
								tooltip: true
							},
							items: [
								{
									xtype: 'button',
									iconCls: 'fa fa-expand',
									text: PSAFS.i18n.text.SELECT,
									bind: {
										permissionLevel: '{protocolRequestData.protocolRequestAssignmentModificationPermissionLevel}'
									},
									listeners: {
										click: 'onModifyRequestBtnClick'
									},
									formLine: true
								},
								{
									fieldLabel: PSAFS.i18n.text.PROTOCOL_TYPE,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolTypeName

								},
								{
									fieldLabel: PSAFS.i18n.text.VALIDITY_PERIOD,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.validityPeriod
								},
								{
									fieldLabel: PSAFS.i18n.text.PROMO_CODE,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.promoCodes
								},
								{
									fieldLabel: PSAFS.i18n.text.BUY_BACK,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolBuybackType
								}
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.protocol.request.fieldset.title.DEALER,
							flex: 1,
							minWidth: 180,
							margin: '0 12 0 0',
							layout: 'form',
							bind: {
								hidden: '{solicitationDependentFieldsHidden}'
							},
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 0,
								hideLabel: true,
								defaultBindProperty: null,
								tooltip: true
							},
							items: [
								{
									fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.dealer.field.title.DEALER_NUMBER,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDealerInfoOTOModel.metadata.dealerNumber,
									bind: {
										value: '{protocolRequestData.dealerInfo.dealerNumber}'
									}
								},
								{
									fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.dealer.field.title.DEALER_NAME,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDealerInfoOTOModel.metadata.dealerName,
									bind: {
										value: '{protocolRequestData.dealerInfo.dealerName}'
									}
								},
								{
									fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.dealer.field.title.CITY,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDealerInfoOTOModel.metadata.city,
									bind: {
										value: '{protocolRequestData.dealerInfo.city}'
									}
								}
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.protocol.request.fieldset.title.SCORING_POINTS,
							width: 310,
							margin: '0 12 0 0',
							layout: 'form',
							hidden: true,
							bind: {
								permissionLevel: '{protocolRequestData.' + PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.viewProtocolRequestScoringDataPermissionLevel.name + '}',
							},
							items: [
								{
									xtype: 'container',
									bind: {
										hidden: '{!protocolRequestData.protocolRequestScoringData.customerReferenceProtocolRequestSolicitationScoringInfo}'
									},
									items: [
										{
											xtype: 'container',
											layout: {
												type: 'hbox',
												align: 'stretch'
											},
											defaults: {
												labelWidth: 75
											},
											items: [
												{
													xtype: 'bcDisplayField',
													fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.scoring_points.CURRENT,
													bind: {
														value: '{protocolRequestData.protocolRequestScoringData.customerReferenceProtocolRequestSolicitationScoringInfo}'
													},
													defaultBindProperty: null,
													renderer: 'scoringPointsPointRenderer',
													width: 170
												},
												{
													xtype: 'bcDisplayField',
													fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.scoring_points.G_LEVEL,
													bind: {
														value: '{protocolRequestData.protocolRequestScoringData.customerReferenceProtocolRequestSolicitationScoringInfo}'
													},
													defaultBindProperty: null,
													renderer: 'scoringPointsGLevelRenderer',
													width: 140
												}
											]
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.scoring_points.SOLICITATION,
											hideLabel: true,
											defaultBindProperty: null,
											tooltip: true,
											bind: {
												permissionLevel: '{protocolRequestData.protocolRequestScoringData.customerReferenceProtocolRequestSolicitationScoringInfo.protocolRequestViewingPermissionLevel}',
												value: '{protocolRequestData.protocolRequestScoringData.customerReferenceProtocolRequestSolicitationScoringInfo}'
											},
											renderer: 'scoringPointsRequestCodeRenderer'
										}
									]
								},
								{
									xtype: 'container',
									bind: {
										hidden: '{!protocolRequestData.protocolRequestScoringData.protocolRequestSolicitationScoringInfo}'
									},
									items: [
										{
											xtype: 'container',
											layout: {
												type: 'hbox',
												align: 'stretch'
											},
											defaults: {
												labelWidth: 75
											},
											items: [
												{
													xtype: 'bcDisplayField',
													fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.scoring_points.NEW,
													bind: {
														value: '{protocolRequestData.protocolRequestScoringData.protocolRequestSolicitationScoringInfo}'
													},
													defaultBindProperty: null,
													renderer: 'scoringPointsPointRenderer',
													width: 170
												},
												{
													xtype: 'bcDisplayField',
													fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.scoring_points.G_LEVEL,
													defaultBindProperty: null,
													bind: {
														value: '{protocolRequestData.protocolRequestScoringData.protocolRequestSolicitationScoringInfo}'
													},
													renderer: 'scoringPointsGLevelRenderer',
													width: 140
												}
											]
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.protocol.request.fieldset.scoring_points.SOLICITATION,
											hideLabel: true,
											defaultBindProperty: null,
											tooltip: true,
											bind: {
												permissionLevel: '{protocolRequestData.protocolRequestScoringData.protocolRequestSolicitationScoringInfo.protocolRequestViewingPermissionLevel}',
												value: '{protocolRequestData.protocolRequestScoringData.protocolRequestSolicitationScoringInfo}'
											},
											renderer: 'scoringPointsRequestCodeRenderer'
										}
									]
								},
								{
									xtype: 'button',
									iconCls: 'fa fa-check-square',
									text: PSAFS.i18n.text.protocol.request.fieldset.button.UPDATE,
									bind: {
										permissionLevel: '{protocolRequestData.protocolRequestScoringData.protocolRequestSolicitationScoringAdoptionPermissionLevel}'
									},
									listeners: {
										click: 'onUpdateScoringPointsClick'
									}
								}
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.WORKFLOW,
							flex: 2,
							minWidth: 600,
							height: '150px',
							layout: {
								type: 'hbox'
							},
							items: [
								{
									xtype: 'container',
									layout: 'vbox',
									items: [
										{
											xtype: 'fieldcontainer',
											fieldLabel: PSAFS.i18n.text.STATUS,
											layout: 'vbox',
											labelAlign: 'top',
											bind: {
												permissionLevel: '{protocolRequestData.protocolRequestStateModificationPermissionLevel}'
											},
											items: [
												{
													xtype: 'button',
													metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolRequestState,
													handler: 'openSaveChangeRequestDialog',
													reference: 'protocolRequestStateButton',
													bind: {
														text: '{protocolRequestData.protocolRequestState.text}'
													},
													width: 170
												}
											],
											margin: '8 0 0 0',
										},
										{
											xtype: 'container',
											layout: 'hbox',
											hidden: true,
											items: [
												{
													xtype: 'box',
													style: 'color: red',
													bind: {
														html: '<i class="fas fa-2x fa-exclamation-triangle" data-qtip="' + PSAFS.i18n.text.protocol.request.carmodelsetinconsistency.TOOLTIP + '"></i>'
													}
												}, {
													xtype: 'displayfield',
													value: PSAFS.i18n.text.protocol.request.carmodelsetinconsistency.MSG,
													width: 130,
												}
											],
											bind: {
												hidden: '{!protocolRequestData.carModelSetInconsistencyWarning}',
											}
										},

									]
								},
								{
									xtype: 'container',
									layout: 'vbox',
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.RESPONSIBLE,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.responsibleUser,
											editable: true,
											hideTrigger: true,
											hidden: true,
											minChars: 3,
											enableKeyEvents: true,
											forceSelection: true,
											labelAlign: 'top',
											margin: '10 0 0 12',
											width: 170,
											bind: {
												//store: '{responsibleUserListStore}',
												permissionLevel: '{protocolRequestData.protocolRequestResponsibleUserFieldPermissionLevel}'
											}
										},
										{
											xtype: 'bcLocalizedEnumCombo',
											fieldLabel: PSAFS.i18n.text.RESPONSIBLE,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.responsibleUserGroup,
											enumName: PSAFS.EnumMetadata.protocol.ProtocolRequestResponsibleUserGroup.systemName,
											editable: true,
											hideTrigger: true,
											minChars: 3,
											enableKeyEvents: true,
											forceSelection: true,
											labelAlign: 'top',
											margin: '10 0 0 12',
											width: 170,
											bind: {
												permissionLevel: '{protocolRequestData.protocolRequestResponsibleUserGroupFieldPermissionLevel}'
											},
											listeners: {
												select: 'onResponsibleUserGroupSelect'
											}
										}
									]
								},
								{

									xtype: 'bcTextArea',
									rowspan: 2,
									flex: 1,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.comment,
									fieldLabel: PSAFS.i18n.text.protocol.request.saveChangeRequestDialog.COMMENT,
									labelStyle: 'vertical-align: top;',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									// disabled: true,
									margin: '0 0 0 12',
									minWidth: 200,
									labelAlign: 'top'
								}
							]
						}
					]
				}]
		},
		{
			xtype: 'bcSlaveTabPanel',
			modalTabModification: true,
			flex: 1,
			height: 300,
			cls: 'panel-with-notification-tabs',
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh',
					refreshrequest: 'refresh',
					modelmodification: 'modelmodificationrefresh'
				}
			}],
			defaultActiveTabPermissionName: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.viewProtocolRequestProtocolDataViewingPermissionLevel.name,
			listeners: {
				activetabmodechange: 'onActiveSubTabModeChange'
			},
			tabItems: [
				{
					xtype: 'psafsProtocolRequestProtocolDataSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.viewProtocolRequestProtocolDataViewingPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged',
						refreshrequest: 'onRefreshRequest'
					},
					bind: {
						glyph: '{protocolRequestDataTabNotification}'
					}
				},
				{
					xtype: 'psafsProtocolRequestCarModelListSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.viewProtocolRequestCarModelListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged',
						refreshrequest: 'onRefreshRequest',
					},
					bind: {
						dataCorrection: '{dataCorrection}',
						glyph: '{protocolRequestCarModelListTabNotification}'
					}
				},
				{
					xtype: 'psafsProfitabilityStudyDataSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.viewProfitabilityStudyDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged',
						refreshrequest: 'onRefreshRequest'
					},
					cls: 'panel-with-notification-glyph',
					bind: {
						glyph: '{profitabilityStudyDataTabNotification}'
					}
				},
				{
					xtype: 'psafsProtocolRequestSolicitationSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.viewProtocolRequestSolicitationDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged',
						refreshrequest: 'onRefreshRequest'
					}
				}
			],
			bind: {
				tabPermissions: '{protocolRequestData}'
			}
		}
	]
})
;