/**
 *
 * @author adam.dressler
 * @since 19.12.2018
 */
Ext.define('SDSC.community.widgets.competition.CompetitionRankingListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscCompetitionRankingListWidget',

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.field.ComboBox',
		'BC.grid.Grid',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.menu.Menu',
		'Ext.tip.ToolTip',
		'Ext.util.Base64',
		'SDSC.i18n',
		'SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel',
		'SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel',
		'SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel',
		'SDSC.community.dataview.plugin.PageSizeLoadingPlugin'
	],

	viewModel: { type: 'sdscCompetitionRankingListWidgetViewModel' },
	controller: 'sdscCompetitionRankingListWidgetController',

	listeners: {
		refresh: 'onRefresh'
	},

	flex: { grow: 1 },

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	tools: [
		{
			type: 'ellipsis-h',
			/**
			 * @param {SDSC.community.widgets.competition.CompetitionRankingListWidget | Ext.Container} widget
			 * @param {Ext.Tool} tool
			 */
			handler: function (widget, tool) {
				if (!tool.toolMenu) {
					tool.toolMenu = widget.add({
						xtype: 'menu',
						items: [
							{
								text: SDSC.i18n.text.DATENEXPORT,
								bind: {
									permissionLevel: '{salesmanRankingListExportBehavior}'
								},
								cls: 'pop-up-menu-button',
								iconCls: 'x-far fa-file-excel',
								handler: function () {
									var grid = widget.lookupReference('salesmanGrid');
									grid.doExport();
								}
							},
							{
								text: SDSC.i18n.text.AUFSTELLUNG_GEWINNE_HERUNTERLADEN,
								bind: {
									permissionLevel: '{districtRankingListExportBehavior}'
								},
								cls: 'pop-up-menu-button',
								iconCls: 'x-far fa-file-excel',
								handler: function () {
									var grid = widget.lookupReference('districtGrid');
									grid.doExport();
								}
							},
							{
								text: SDSC.i18n.text.DATENEXPORT,
								bind: {
									permissionLevel: '{regionRankingListExportBehavior}'
								},
								cls: 'pop-up-menu-button',
								iconCls: 'x-far fa-file-excel',
								handler: function () {
									var grid = widget.lookupReference('regionGrid');
									grid.doExport();
								}
							}
						]
					});
				}

				tool.toolMenu.showBy(tool.element, 'tr-br?');
			}
		}
	],

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'hbox',
				align: 'right'
			},
			hidden: true,
			bind: {
				hidden: '{rankingListFilterHidden}'
			},

			cls: 'default-margin',
			items: [
				{
					xtype: 'bcComboBox',
					placeholder: SDSC.i18n.text.VERKAUFER,
					queryMode: 'local',
					valueField: BC.ToMetadata.LocalizedEnumOTO.fields.id.name,
					displayField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
					defaultBindProperty: 'value',
					hidden: true,
					disabled: true,
					margin: '0 10 0 0',
					height: 34,
					bind: {
						behavior: '{districtRankingComboBehavior}',
						store: '{rankingTypeStore}',
						value: '{rankingTypeSelection}'
					},
					listeners: {
						change: function () {
							var store = this.lookupViewModel().getStore(this.getValue().toLowerCase() + 'RankingStore');

							if (store) {
								store.removeAll();
								store.page = 1;
								store.currentPage = 1;
							}
						}
					}
				},
				{
					xtype: 'bcComboBox',
					placeholder: SDSC.i18n.text.VERKAUFER_GROSSKUNDEN,
					valueField: BC.ToMetadata.LocalizedEnumOTO.fields.id.name,
					displayField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
					width: 200,
					margin: '0 10 0 0',
					height: 34,
					hidden: true,
					disabled: true,
					bind: {
						behavior: '{salesmanGroupComboBehavior}',
						store: '{salesmanGroupStore}',
						value: '{salesmanGroupSelection}'
					},
					listeners: {
						change: 'onApplyFilter'
					}
				}
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'bcGrid',
			// gridConfig: 'DEFAULT',
			reference: 'salesmanGrid',
			ui: 'seasc-grid',
			cls: 'competition-ranking-grid salesman-grid',
			plugins: {
				sdscPageSizeLoadingPlugin: {
					ignoreStoreExtraParams: true
				}
			},
			columnMenu: null,
			hidden: true,
			flex: { grow: 1 },
			bind: {
				gridConfig: '{salesmanGridConfig}',
				store: '{salesmanRankingStore}',
				hidden: "{rankingTypeSelection !== 'SALESMAN'}",
				selection: '{salesmanSelection}',
				requestConfig: '{requestConfig}'
			},
			listeners: {
				columnsort: 'refreshRows'
			},
			itemConfig: {
				listeners: {
					painted: 'onRankingListRowPainted',
					refresh: 'refreshRows',
					columnsort: 'refreshRows',
					updatedata: 'refreshRows'
				}
			},
			columns: [
				{
					text: '#',
					tooltip: SDSC.i18n.text.KEY81,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.position.name,
					align: 'right',
					width: 60
				},
				{
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.salesmanStatus.name,
					width: 25,
					encodeHtml: false,
					renderer: function (value, record, dataIndex, cell) {
						cell.removeCls(cell.trophyCls);

						if (value) {
							var trophyCls = 'trophy-' + value.id;
							cell.addCls(trophyCls);
							cell.trophyCls = trophyCls;
							return '  ';
						}
					}
				},
				{
					tooltip: SDSC.i18n.text.AGREEMENT,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.agreementAccepted.name,
					encodeHtml: false,
					renderer: function (value, record, dataIndex, cell) {
						cell.removeCls('agreement-accepted');
						if (!value) {
							cell.addCls('agreement-accepted');
							var tooltip = Ext.create({
								xtype: 'tooltip',
								target: cell,
								html: SDSC.i18n.text.competition.ranking.tooltip.AGREEMENT_NOT_YET_ACCEPTED,
								showDelay: 0
							});
							cell.setEncodeHtml(false);
							if (cell.id && document.getElementById(cell.id)) {
								document.getElementById(cell.id).addEventListener('mouseleave', function () {
									tooltip.hide();
								})
							}
						}
						return '';
					},
					width: 25
				},
				{
					text: SDSC.i18n.text.KEY206,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.firstName.name,
					cell: {
						encodeHtml: false
					},
					renderer: function (value, record) {
						var me = this;
						if (record.get('memberViewingPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
							return BC.utils.LinkUtils.generateLink(value, function () {
								me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.MEMBER.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({
									memberId: record.get('memberId')
								})), true);
							})
						}

						return value
					},
					flex: { grow: 1 }
					//width: 200
				},
				{
					text: SDSC.i18n.text.NACHNAME,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.lastName.name,
					cell: {
						encodeHtml: false
					},
					renderer: function (value, record) {
						var me = this;
						if (record.get('memberViewingPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
							return BC.utils.LinkUtils.generateLink(value, function () {
								me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.MEMBER.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({
									memberId: record.get('memberId')
								})), true);
							})
						}

						return value
					},
					flex: { grow: 2 }
				},
				{
					text: SDSC.i18n.text.HDL__NR_,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.dealerNumber.name,
					width: 80
				},
				{
					text: SDSC.i18n.text.HANDLER_NAME,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.dealerName.name,
					flex: { grow: 2 }
				},
				{
					text: SDSC.i18n.text.REGION,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.regionName.name,
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.GEBIET,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.districtName.name,
					width: 100,
				},
				{
					text: SDSC.i18n.text.VERKAUFE,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.salesCount.name,
					align: 'right',
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.PUNKTE,
					tooltip: SDSC.i18n.text.PUNKTE_AUS_VERKAUFEN,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.salesPoints.name,
					align: 'right',
					cell: {
						encodeHtml: false
					},
					renderer: function (value, record) {
						var me = this;
						if (record.get('saleRegistrationListViewingPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
							return BC.utils.LinkUtils.generateLink(value, function () {
								function redirectTo() {
									me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_SALE_REGISTRATION_LIST.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({
										competitionId: me.lookupViewModel().get('competitionId'),
										salesmanId: record.get('salesmanId')
									})), true);
								}

								if (me.lookupViewModel().get('salesmanContextSelectionPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
									BC.utils.RequestUtils
										.ajax({
											url: 'system/changeEmulatedSalesmanContext.json',
											params: { salesmanId: record.get('salesmanId') }
										})
										.then(function (result) {
											if (result.success) {
												redirectTo();
											}
										})
										.done();
								} else {
									redirectTo();
								}
							})
						}

						return value
					},
					width: 100
				},
				{
					text: SDSC.i18n.text.COINS,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.totalCoins.name,
					align: 'right',
					width: 100
				},
				{
					text: SDSC.i18n.text.TROPHAEN,
					tooltip: SDSC.i18n.text.PUNKTE_AUS_TROPHAEN,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.trophyPoints.name,
					align: 'right',
					cell: {
						encodeHtml: false
					},
					renderer: function (value, record) {
						var me = this;
						if (record.get('viewSalesmanTrophiesPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
							return BC.utils.LinkUtils.generateLink(value, function () {

								function redirectTo() {
									me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.TROPHIES.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({
										competitionId: me.lookupViewModel().get('competitionId')
									})), true);
								}

								if (me.lookupViewModel().get('salesmanContextSelectionPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
									BC.utils.RequestUtils
										.ajax({
											url: 'system/changeEmulatedSalesmanContext.json',
											params: { salesmanId: record.get('salesmanId') }
										})
										.then(function (result) {
											if (result.success) {
												redirectTo();
											}
										})
										.done();
								} else {
									redirectTo();
								}
							})
						}

						return value
					},
					width: 100
				},
				{
					text: SDSC.i18n.text.GESAMT,
					tooltip: SDSC.i18n.text.PUNKTE_GESAMT,
					dataIndex: SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.totalPoints.name,
					cell: {
						encodeHtml: false
					},
					renderer: function (value, record) {
						var me = this;
						if (record.get('saleRegistrationListViewingPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
							return BC.utils.LinkUtils.generateLink(value, function () {

								function redirect() {
									me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_SALE_REGISTRATION_LIST.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({
										competitionId: me.lookupViewModel().get('competitionId'),
										salesmanId: record.get('salesmanId')
									})), true);
								}

								if (me.lookupViewModel().get('salesmanContextSelectionPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
									BC.utils.RequestUtils
										.ajax({
											url: 'system/changeEmulatedSalesmanContext.json',
											params: { salesmanId: record.get('salesmanId') }
										})
										.then(function (result) {
											if (result.success) {
												redirect();
											}
										})
										.done();
								} else {
									redirect();
								}
							})
						}

						return value
					},
					align: 'right',
					width: 120
				}
			]
		},
		{
			xtype: 'bcGrid',
			gridConfig: 'later',
			ui: 'seasc-grid',
			reference: 'districtGrid',
			cls: 'competition-ranking-grid district-grid',
			listeners: {
				painted: 'onRankingListRowPainted',
				refresh: 'refreshRows',
				columnsort: 'refreshRows',
				updatedata: 'refreshRows'
			},

			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			bind: {
				store: '{districtRankingStore}',
				hidden: "{rankingTypeSelection !== 'DISTRICT'}",
				gridConfig: '{districtGridConfig}',
				requestConfig: '{requestConfig}'
			},
			selectable: {
				rows: false
			},
			flex: { grow: 1 },
			columnMenu: null,
			hidden: true,
			height: 200,
			columns: [
				{
					text: '#',
					tooltip: SDSC.i18n.text.KEY81,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.position.name,
					align: 'right',
					width: 50
				},
				{
					text: SDSC.i18n.text.GEBIET,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.districtName.name,
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.ANZAHL_VERKAUFER,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.salesmenCount.name,
					align: 'right',
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.VERKAUFE,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.salesCount.name,
					align: 'right',
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.PUNKTE,
					tooltip: SDSC.i18n.text.PUNKTE_AUS_VERKAUFEN,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.salesPoints.name,
					align: 'right',
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.COINS,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.totalCoins.name,
					align: 'right',
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.TROPHAEN,
					tooltip: SDSC.i18n.text.PUNKTE_AUS_TROPHAEN,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.trophyPoints.name,
					align: 'right',
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.GESAMT,
					tooltip: SDSC.i18n.text.PUNKTE_GESAMT,
					dataIndex: SDSC.modelGen.competition.ranking.DistrictRankingItemOTOModel.metadata.totalPoints.name,
					align: 'right',
					flex: { grow: 1 }
				}
			]
		},
		{
			xtype: 'bcGrid',
			ui: 'seasc-grid',
			reference: 'regionGrid',
			cls: 'competition-ranking-grid region-grid',
			gridConfig: 'later',

			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			bind: {
				store: '{regionRankingStore}',
				hidden: "{rankingTypeSelection !== 'REGION'}",
				gridConfig: '{regionGridConfig}',
				requestConfig: '{requestConfig}'
			},
			selectable: {
				rows: false
			},
			listeners: {
				painted: 'onRankingListRowPainted',
				refresh: 'refreshRows',
				columnsort: 'refreshRows',
				updatedata: 'refreshRows'
			},
			flex: { grow: 1 },
			columnMenu: null,
			hidden: true,
			height: 200,
			columns: [
				{
					text: '#',
					tooltip: SDSC.i18n.text.KEY81,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.position.name,
					align: 'right',
					width: 50
				},
				{
					text: SDSC.i18n.text.REGION,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.regionName.name,
					flex: { grow: 1 }
				},
				{
					text: SDSC.i18n.text.ANZAHL_VERKAUFER,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.salesmenCount.name,
					align: 'right',
					width: 150
				},
				{
					text: SDSC.i18n.text.VERKAUFE,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.salesCount.name,
					align: 'right',
					width: 150
				},
				{
					text: SDSC.i18n.text.PUNKTE,
					tooltip: SDSC.i18n.text.PUNKTE_AUS_VERKAUFEN,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.salesPoints.name,
					align: 'right',
					width: 150
				},
				{
					text: SDSC.i18n.text.COINS,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.totalCoins.name,
					align: 'right',
					width: 150
				},
				{
					text: SDSC.i18n.text.TROPHAEN,
					tooltip: SDSC.i18n.text.PUNKTE_AUS_TROPHAEN,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.trophyPoints.name,
					align: 'right',
					width: 150
				},
				{
					text: SDSC.i18n.text.GESAMT,
					tooltip: SDSC.i18n.text.PUNKTE_GESAMT,
					dataIndex: SDSC.modelGen.competition.ranking.RegionRankingItemOTOModel.metadata.totalPoints.name,
					align: 'right',
					width: 150
				}
			]
		}
	]
});
