/**
 * MainNavigationBar
 *
 * @author Sreeraj Rajappan
 * @since 14-11-2018
 */
Ext.define('SDSC.component.view.main.MainNavigationBar', {
	extend: 'SDSC.component.ResponsiveContainer',
	alias: 'widget.sdscMainNavigationBar',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.ResourceUtils',
		'Ext.layout.HBox',
		'Ext.menu.Menu',
		'Ext.util.Base64',
		'SDSC.i18n',
		'SDSC.view.component.main.MainMenuButton'
	],

	uses: [
		'BC.utils.RequestUtils'
	],

	config: {
		userSessionInfo: null,
		isHorizontal: null
	},

	viewModel: {
		data: {
			IIIButtonHidden: false,
			buttonsHidden: true,
			menuLayout: 'vbox',
			activeItemHidden: true
		}
	},

	responsiveConfig: {
		extra_small: { isHorizontal: false },
		small: { isHorizontal: false },
		medium: { isHorizontal: true },
		large: { isHorizontal: true },
		extra_large: { isHorizontal: true }
	},

	dynamicSubMenuItems: [],

	updateIsHorizontal: function (newVal) {
		var me = this,
			vm = this.lookupViewModel();

		if (this.down('#vertical-home-button')) {
			this.down('#vertical-home-button').setCls('menu-hidden');
		}

		if (this.down('#community-button')) {
			this.down('#community-button').removeCls('button-vertical-menu-expanded');
		}

		if (this.down('#participation-button')) {
			this.down('#participation-button').removeCls('button-vertical-menu-expanded');
		}

		if (this.down('#admin-button')) {
			this.down('#admin-button').removeCls('button-vertical-menu-expanded');
		}


		vm.set('horizontalMenuVisible', newVal);
		vm.set('competitionVerticalSubMenuHidden', true);
		vm.set('communityVerticalSubMenuHidden', true);
		vm.set('adminVerticalSubMenuHidden', true);

		if (this.dynamicSubMenuItems) {
			this.dynamicSubMenuItems.forEach(function (submenuHiddenVmName) {
				vm.set(submenuHiddenVmName, true);

				if (me.down('#' + submenuHiddenVmName)) {
					me.down('#' + submenuHiddenVmName).removeCls('button-vertical-menu-expanded');
				}
			})
		}

		if (newVal) {
			vm.set('menuLayout', 'hbox');
			vm.set('buttonsHidden', false);
			vm.set('activeItemHidden', true);
			vm.set('hideVerticalSubMenu', true);
			vm.set('mainMenuButtonTextAlign', 'center');
		} else {
			vm.set('menuLayout', 'vbox');
			vm.set('buttonsHidden', true);
			vm.set('activeItemHidden', false);
			vm.set('mainMenuButtonTextAlign', 'left');
		}
	},

	listeners: {
		viewActivated: function (view) {
			var viewType = view.viewType,
				viewParams = view.viewParams || {};

			var button = this.items.items.filter(function (button) {
				if (button.competitionId && viewParams.competitionId) {
					return button.competitionId === viewParams.competitionId
						&& button.mainMenuType === viewType.mainMenuType
						&& button.getHidden() === false
				}

				return button.mainMenuType === viewType.mainMenuType && button.getHidden() === false
			})[0];

			this.activeMenuButton = this.activeMenuButton || {};

			this.activeMenuButton.removeCls && this.activeMenuButton.removeCls('activeMenuButton');
			this.activeMenuButton = null;

			if (button) {
				this.activeMenuButton = button;
				button.addCls('activeMenuButton');
			}
		}
	},

	layout: 'hbox',
	bind: {
		layout: '{menuLayout}'
	},

	shadow: false,
	cls: 'main-navigation-bar',
	margin: '15 0',

	/**
	 *
	 * @param {SDSC.session.UserSessionInfoOTO} userSessionInfo
	 */
	updateUserSessionInfo: function (userSessionInfo) {
		var me = this,
			vm = this.getViewModel();

		if (!Ext.isObject(userSessionInfo.userActionPermissions)) {
			return;
		}

		hideVerticalButtons = function () {
			var menu = me,
				vm = me.lookupViewModel();

			vm.set('competitionVerticalSubMenuHidden', true);
			vm.set('communityVerticalSubMenuHidden', true);
			vm.set('adminVerticalSubMenuHidden', true);
			vm.set('buttonsHidden', true);
			vm.set('verticalMenuToggleCls', 'menu-hidden');

			if (menu.down('#community-button')) {
				menu.down('#community-button').removeCls('button-vertical-menu-expanded');
			}
			if (menu.down('#paticipation-button')) {
				menu.down('#paticipation-button').removeCls('button-vertical-menu-expanded');
			}
			if (menu.down('#admin-button')) {
				menu.down('#admin-button').removeCls('button-vertical-menu-expanded');
			}

			if (menu.dynamicSubMenuItems) {
				menu.dynamicSubMenuItems.forEach(function (submenuHiddenVmName) {
					vm.set(submenuHiddenVmName, true);

					if (menu.down('#' + submenuHiddenVmName)) {
						menu.down('#' + submenuHiddenVmName).removeCls('button-vertical-menu-expanded');
					}
				})
			}
		};

		var userActionPermissions = userSessionInfo.userActionPermissions,
			competitionMenuList = userSessionInfo.competitionMenuList;

		var cPermissionLevel = BC.EnumMetadata.permissionLevel.constants,
			createSubMenuButton = function (text, handler, layout, hiddenVmName, routeName, mainMenuType, activeItemlabel) {

				var button = {
					xtype: 'sdscMainMenuButton',
					text: text,
					hidden: layout === 'vertical',
					textAlign: layout === 'horizontal' ? 'left' : 'center',
					cls: 'main-menu-button ' + layout + '-main-menu-button main-sub-menu-button',
					bind: layout === 'vertical' ? {
						hidden: '{' + hiddenVmName + '}'
					} : {},
					handler: function (button) {
						vm.set('activeItemlabel', activeItemlabel || text);
						if (layout === 'vertical') {
							hideVerticalButtons();
						} else {
							this.up('menu').hide();
						}

						handler(button);
					},
					routeName: routeName,
					mainMenuType: mainMenuType
				};

				return button
			},
			createCompetitionSubMenuButton = function (text, handler, layout, hiddenVmName, routeName, mainMenuType, activeItemlabel, item, competitionSubmenuListName) {
				var button = {
					xtype: 'sdscMainMenuButton',
					text: text,
					hidden: layout === 'vertical',
					textAlign: layout === 'horizontal' ? 'left' : 'center',
					cls: 'main-menu-button ' + layout + '-main-menu-button main-sub-menu-button',
					menuAlign: 'tl-tr',
					bind: layout === 'vertical' ? {
						hidden: '{' + hiddenVmName + '}'
					} : {},
					listeners: {
						painted: function (button) {
							if (!this.getMenu()) {
								this.setMenu(
									{
										xtype: 'menu',
										cls: 'sdsc-aligned-menu',
										hidden: true,
										listeners: {
											beforeShow: function (cmp) {
												var vm = cmp.lookupViewModel();

												if (vm.get('menuLayout') === 'vbox') {
													if (vm.get(competitionSubmenuListName) === false) {
														vm.set(competitionSubmenuListName, true);
													} else {
														vm.set(competitionSubmenuListName, false);
													}
												}

												return vm.get('menuLayout') === 'hbox'
											}
										},
										items: getCompetitionChildSubMenu(layout, hiddenVmName, item, button) // add items to button menu for horizontalLayout
									}
								)
							}
						}
					},
					routeName: routeName,
					mainMenuType: mainMenuType
				};
				return button
			};

		var getCompetitionChildSubMenu = function (layout, hiddenVmName, item, button) {
			var subMenuItems = [],
				openSlotMachineWindowFunction = function (url) {
					if (url) {
						window.open(url, 'slotMachineWindow');
					}
				};

			if (item.viewInformationPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.VIEWINFORMATION,
						function (button) {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_INFORMATION.routeName + '/' +
								Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: item.competitionId })),
								true);
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.viewIntroductionPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.VIEWINTRODUCTION,
						function (button) {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_INFORMATION.routeName + '/' +
								Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: item.competitionId })),
								true);
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.viewRulesPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.VIEWRULES,
						function (button) {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.viewSalesRatingPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.MEINE_VERKAUFSENTWICKLUNG1,
						function (button) {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_SALES_RATING.routeName + '/' +
								Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: item.competitionId })), true);
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.viewRankingListPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.MEINE_PLATZIERUNG,
						function (button) {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_RANKING_LIST.routeName + '/' +
								Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: item.competitionId })),
								true);
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.viewSaleRegistrationListPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.GEWERTETE_VERKAUFE,
						function (button) {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_SALE_REGISTRATION_LIST.routeName + '/' +
								Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: item.competitionId })),
								true);
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.viewSlotMachinePermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.VIEWSLOTMACHINE,
						function () {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}

							BC.utils.RequestUtils
								.ajax({
									url: 'slotMachine/readSlotMachineUrl.json',
									params: {
										competitionId: item.competitionId
									}
								})
								.then(function (result) {
									if (result.success && result.data) {
										openSlotMachineWindowFunction(result.data.url);
									}
								})
								.done();
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.viewSlotMachineConfigurationPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.VIEWSLOTMACHINECONFIG,
						function () {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}

							BC.utils.RequestUtils
								.ajax({
									url: 'slotMachineConfig/readSlotMachineConfigUrl.json',
									params: {
										competitionId: item.competitionId
									}
								})
								.then(function (result) {
									if (result.success && result.data) {
										openSlotMachineWindowFunction(result.data.url);
									}
								})
								.done();
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.invalidSaleRegistrationReportGenerationPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.REPORT + ' - ' + SDSC.i18n.text.INVALID_SALE_REGISTRATION,
						function () {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}

							BC.utils.ResourceUtils.generateAndDownloadDocument({
								refreshType: 'wait',
								isModern: true,
								requestConfig: {
									url: 'competition/readInvalidSaleRegistrationReportAsyncProcess.json',
									params: BC.utils.RequestUtils.encodeRequestParams({ competitionId: item.competitionId })
								}
							}, true);
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			if (item.salesmanRankingReportGenerationPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuItems.push(
					createSubMenuButton(
						SDSC.i18n.text.REPORT + ' - ' + SDSC.i18n.text.SALESMAN_RANKING_LIST,
						function () {
							if (button.up('menu')) {
								button.up('menu').hide();

								if (button.up('menu').up('menu')) {
									button.up('menu').up('menu').hide()
								}
							}

							BC.utils.ResourceUtils.generateAndDownloadDocument({
								refreshType: 'wait',
								isModern: true,
								requestConfig: {
									url: 'competition/readSalesmanRankingListReportAsyncProcess.json',
									params: BC.utils.RequestUtils.encodeRequestParams({ competitionId: item.competitionId })
								}
							}, true);
						},
						layout, hiddenVmName, null, null, item.label)
				);
			}

			return subMenuItems;
		};

		Ext.suspendLayouts();

		this.removeAll();

		this.add({
			flex: 1
		});

		if (true) { // check permissions for Home button here
			this.add({
				xtype: 'sdscMainMenuButton',
				text: '',
				height: 30,
				hidden: true,
				cls: 'menu-hidden',
				itemId: 'vertical-home-button',
				bind: {
					text: '{activeItemlabel}',
					hidden: '{activeItemHidden}',
					cls: '{verticalMenuToggleCls}'
				},
				handler: function () {
					var me = this,
						vm = this.lookupViewModel(),
						showButtons = function () {
							me.lookupViewModel().set('buttonsHidden', false);
							vm.set('verticalMenuToggleCls', 'menu-expanded');
						},
						hideButtons = function () {
							me.lookupViewModel().set('buttonsHidden', true);
							me.lookupViewModel().set('hideVerticalSubMenu', true);
							vm.set('communityVerticalSubMenuHidden', true);
							vm.set('adminVerticalSubMenuHidden', true);
							hideVerticalButtons();
							vm.set('verticalMenuToggleCls', 'menu-hidden');
						};
					me.lookupViewModel().get('buttonsHidden') ? showButtons() : hideButtons();
				}
			});

			this.add({
				xtype: 'sdscMainMenuButton',
				text: SDSC.i18n.text.HOME,
				mainMenuType: SDSC.EnumMetadata.view.ViewType.constants.HOME.name,
				handler: function () {
					vm.set('activeItemlabel', this.getText());
					this.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.HOME.routeName, true);
				}
			});
		}

		// Community subMenu
		var getCommunitySubMenu = function (layout, hiddenVmName) {
			var communitySubMenu = [],
				mainMenuType = SDSC.EnumMetadata.view.MainMenuType.constants.COMMUNITY.name;

			// $$Foren
			if (userActionPermissions.viewForumListPermissionLevel === cPermissionLevel.ENABLED.name) {
				communitySubMenu.push(createSubMenuButton(SDSC.i18n.text.FOREN, function () {
					me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST.routeName, true);
				}, layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST.routeName, mainMenuType, SDSC.i18n.text.COMMUNITY));
			}

			// $$Galerien
			if (userActionPermissions.viewGalleryListPermissionLevel === cPermissionLevel.ENABLED.name) {
				communitySubMenu.push(createSubMenuButton(SDSC.i18n.text.GALERIEN, function () {
					me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.GALLERY_LIST.routeName, true);
				}, layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.GALLERY_LIST.routeName, mainMenuType, SDSC.i18n.text.COMMUNITY));
			}

			// $$Mitglieder
			if (userActionPermissions.viewMemberListPermissionLevel === cPermissionLevel.ENABLED.name) {
				communitySubMenu.push(createSubMenuButton(SDSC.i18n.text.KEY75, function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.MEMBER_LIST.routeName, true);
					}, layout, hiddenVmName,
					SDSC.EnumMetadata.view.ViewType.constants.MEMBER_LIST.routeName, mainMenuType, SDSC.i18n.text.COMMUNITY
				));
			}

			//Meine Seiten
			if (userActionPermissions.viewCurrentMemberPermissionLevel === cPermissionLevel.ENABLED.name) {
				communitySubMenu.push(createSubMenuButton(SDSC.i18n.text.MEINE_SEITE, function () {
					me.lookupController().redirectTo(
						SDSC.EnumMetadata.view.ViewType.constants.MEMBER.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({ memberId: null })),
						true);
				}, layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.MEMBER.routeName, mainMenuType, SDSC.i18n.text.COMMUNITY));
			}

			if (layout === 'vertical') {
				communitySubMenu.forEach(function (button) {
					button.cls = button.cls + ' level-2-button'
				});
			}

			return communitySubMenu
		};

		if (getCommunitySubMenu().length) {

			this.add({
				xtype: 'sdscMainMenuButton',
				text: SDSC.i18n.text.COMMUNITY,
				mainMenuType: SDSC.EnumMetadata.view.MainMenuType.constants.COMMUNITY.name,
				itemId: 'community-button',
				menu: {
					xtype: 'menu',
					cls: 'sdsc-aligned-menu',
					hidden: true,
					listeners: {
						beforeShow: function (cmp) {
							var vm = cmp.lookupViewModel(),
								btn = cmp.up();

							if (vm.get('menuLayout') === 'vbox') {
								if (vm.get('communityVerticalSubMenuHidden') === false) {
									vm.set('communityVerticalSubMenuHidden', true);
									btn.removeCls('button-vertical-menu-expanded');
								} else {
									vm.set('communityVerticalSubMenuHidden', false);
									btn.addCls('button-vertical-menu-expanded');
								}
							}

							return vm.get('menuLayout') === 'hbox'
						}
					},
					items: getCommunitySubMenu('horizontal', 'communityVerticalSubMenuHidden') // add items to button menu for horizontalLayout
				}
			});

			this.add(getCommunitySubMenu('vertical', 'communityVerticalSubMenuHidden'));
		}

		var me = this;

		var getCompetitionMainSubMenu = function (layout, hiddenVmName, routeName) {
			var subMenuList = [];
			competitionMenuList.forEach(function (item, index) {

				var competitionSubmenuListName = 'CMP' + item.competitionId.split(':').pop();

				me.dynamicSubMenuItems.push(competitionSubmenuListName);

				var button = createCompetitionSubMenuButton(item.label,
					function () {
					},
					layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.SALES_RATING.routeName, item.mainMenuType, SDSC.i18n.text.MEINE_VERKAUFE, item, competitionSubmenuListName);

				if (layout === 'vertical') {
					button.cls = button.cls + ' level-2-button';
				}

				subMenuList.push(button);

				if (layout === 'vertical') {
					var competitionChildSubMenu = getCompetitionChildSubMenu(layout, competitionSubmenuListName, item);

					competitionChildSubMenu.forEach(function (button) {
						button.cls = button.cls + ' level-3-button'
					});

					subMenuList = subMenuList.concat(competitionChildSubMenu);
				}
			});

			if (userActionPermissions.viewTrophiesViewingPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuList.push(
					createSubMenuButton(
						SDSC.i18n.text.MEINE_TROPHAEN, function () {
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.TROPHIES.routeName, true);
						}, layout, hiddenVmName,
						SDSC.EnumMetadata.view.ViewType.constants.TROPHIES.routeName, SDSC.EnumMetadata.view.MainMenuType.constants.COMPETITION.name, SDSC.i18n.text.WETTBEWERBE
					)
				);
			}

			if (userActionPermissions.viewSalesmanPrizePermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuList.push(createSubMenuButton(SDSC.i18n.text.KEY189, function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALESMAN_PRIZE.routeName, true);
					}, layout, hiddenVmName,
					SDSC.EnumMetadata.view.ViewType.constants.SALESMAN_PRIZE.routeName, SDSC.EnumMetadata.view.MainMenuType.constants.COMPETITION.name, SDSC.i18n.text.WETTBEWERBE
				));
			}

			if (userActionPermissions.viewPrizeListPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenuList.push(createSubMenuButton(SDSC.i18n.text.GEWINNUBERSICHT_ALLER_TEILNEHMER, function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.PRIZE_LIST.routeName, true);
					}, layout, hiddenVmName,
					SDSC.EnumMetadata.view.ViewType.constants.PRIZE_LIST.routeName, SDSC.EnumMetadata.view.MainMenuType.constants.COMPETITION.name, SDSC.i18n.text.WETTBEWERBE
				));
			}

			return subMenuList
		};

		if (getCompetitionMainSubMenu().length) {
			this.add({
				xtype: 'sdscMainMenuButton',
				text: SDSC.i18n.text.WETTBEWERBE,
				mainMenuType: SDSC.EnumMetadata.view.MainMenuType.constants.COMPETITION.name,
				itemId: 'competition-button',
				menu: {
					xtype: 'menu',
					cls: 'sdsc-aligned-menu',
					listeners: {
						beforeShow: function (cmp) {
							var vm = cmp.lookupViewModel(),
								btn = cmp.up();

							if (vm.get('menuLayout') === 'vbox') {
								if (vm.get('competitionVerticalSubMenuHidden') === false) {

									if (me.dynamicSubMenuItems) {
										me.dynamicSubMenuItems.forEach(function (submenuHiddenVmName) {
											vm.set(submenuHiddenVmName, true);

											if (me.down('#' + submenuHiddenVmName)) {
												me.down('#' + submenuHiddenVmName).removeCls('button-vertical-menu-expanded');
											}
										})
									}

									vm.set('competitionVerticalSubMenuHidden', true);
									btn.removeCls('button-vertical-menu-expanded');
								} else {
									vm.set('competitionVerticalSubMenuHidden', false);
									btn.addCls('button-vertical-menu-expanded');
								}
							}

							return vm.get('menuLayout') === 'hbox'
						}
					},
					items: getCompetitionMainSubMenu('horizontal', 'competitionVerticalSubMenuHidden') // add items to button menu for horizontalLayout
				}
			});

			this.add(getCompetitionMainSubMenu('vertical', 'competitionVerticalSubMenuHidden'));
		}


		// help&Info subMenu
		var getHelpInfoSubMenu = function (layout, hiddenVmName, routeName) {
			var subMenu = [],
				mainMenuType = SDSC.EnumMetadata.view.MainMenuType.constants.PARTICIPATION.name;

			// $$Teilnahmebedingungen
			if (userActionPermissions.viewParticipationPermissionLevel === cPermissionLevel.ENABLED.name) {
				subMenu.push(createSubMenuButton(
					SDSC.i18n.text.TEILNAHMEBEDINGUNGEN,
					function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.PARTICIPATION.routeName + '/' +
							Ext.util.Base64.encode(Ext.JSON.encode({
								memberId: me.lookupViewModel().get('userSessionInfo.userId')
							})), true);
					},
					layout,
					hiddenVmName,
					SDSC.EnumMetadata.view.ViewType.constants.PARTICIPATION.routeName, mainMenuType, SDSC.i18n.text.HILFE___INFO));
			}

			if (layout === 'vertical') {
				subMenu.forEach(function (button) {
					button.cls = button.cls + ' level-2-button'
				});
			}

			return subMenu
		};

		if (getHelpInfoSubMenu().length) {

			this.add({
				xtype: 'sdscMainMenuButton',
				text: SDSC.i18n.text.HILFE___INFO,
				mainMenuType: SDSC.EnumMetadata.view.MainMenuType.constants.PARTICIPATION.name,
				itemId: 'participation-button',
				menu: {
					xtype: 'menu',
					cls: 'sdsc-aligned-menu',
					hidden: true,
					listeners: {
						beforeShow: function (cmp) {
							var vm = cmp.lookupViewModel(),
								btn = cmp.up();

							if (vm.get('menuLayout') === 'vbox') {
								if (vm.get('communityVerticalSubMenuHidden') === false) {
									vm.set('communityVerticalSubMenuHidden', true);
									btn.removeCls('button-vertical-menu-expanded');
								} else {
									vm.set('communityVerticalSubMenuHidden', false);
									btn.addCls('button-vertical-menu-expanded');
								}
							}

							return vm.get('menuLayout') === 'hbox'
						}
					},
					items: getHelpInfoSubMenu('horizontal', 'communityVerticalSubMenuHidden') // add items to button menu for horizontalLayout
				}
			});

			this.add(getHelpInfoSubMenu('vertical', 'communityVerticalSubMenuHidden'));
		}

		// sales subMenu
		var getSalesSubMenu = function (layout, hiddenVmName, routeName) {
			var salesSubMenu = [],
				mainMenuType = SDSC.EnumMetadata.view.ViewType.constants.SALES_RATING.mainMenuType;

			// $$Sales Rating
			if (userActionPermissions.viewSalesRatingPermissionLevel === cPermissionLevel.ENABLED.name) {
				salesSubMenu.push(createSubMenuButton(SDSC.i18n.text.MEINE_VERKAUFSENTWICKLUNG1, function () {
					me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALES_RATING.routeName, true);
				}, layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.SALES_RATING.routeName, mainMenuType, SDSC.i18n.text.MEINE_VERKAUFE));
			}

			if (userActionPermissions.viewSaleRegistrationListPermissionLevel === cPermissionLevel.ENABLED.name) {
				salesSubMenu.push(createSubMenuButton(SDSC.i18n.text.VERKAUFE_MELDEN1, function () {
						me.lookupController().redirectTo(
							SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName, true);
					}, layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName, mainMenuType, SDSC.i18n.text.MEINE_VERKAUFE)
				);
			}

			if (layout === 'vertical') {
				salesSubMenu.forEach(function (button) {
					button.cls = button.cls + ' level-2-button'
				});
			}

			return salesSubMenu
		};

		if (getSalesSubMenu().length) {
			this.add({
				xtype: 'sdscMainMenuButton',
				text: SDSC.i18n.text.MEINE_VERKAUFE,
				menu: {
					xtype: 'menu',
					cls: 'sdsc-aligned-menu',
					listeners: {
						beforeShow: function (cmp) {
							var vm = cmp.lookupViewModel(),
								btn = cmp.up();

							if (vm.get('menuLayout') === 'vbox') {
								if (vm.get('salesVerticalSubMenuHidden') === false) {
									vm.set('salesVerticalSubMenuHidden', true);
									btn.removeCls('button-vertical-menu-expanded');
								} else {
									vm.set('salesVerticalSubMenuHidden', false);
									btn.addCls('button-vertical-menu-expanded');
								}
							}

							return vm.get('menuLayout') === 'hbox'
						}
					},
					items: getSalesSubMenu('horizontal', 'salesVerticalSubMenuHidden') // add items to button menu for horizontalLayout
				}
			});

			this.add(getSalesSubMenu('vertical', 'salesVerticalSubMenuHidden'));
		}

		// ADMIN
		var getAdminSubMenu = function (layout, hiddenVmName, activeItemlabel) {
			var adminMenu = [];

			// User list
			if (BC.utils.BehaviorUtils.isEnabled(userActionPermissions.viewUserListPermissionLevel)) {
				adminMenu.push(createSubMenuButton(
					SDSC.i18n.text.ALLE_TEILNEHMER,
					function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.USER_LIST.routeName, true);
					},
					layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.USER_LIST.routeName, null, activeItemlabel));
			}
			// User account group list
			if (BC.utils.BehaviorUtils.isEnabled(userActionPermissions.viewUserAccountGroupListPermissionLevel)) {
				adminMenu.push(createSubMenuButton(
					SDSC.i18n.text.KONTOVERLINKUNGEN,
					function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.USER_ACCOUNT_GROUP_LIST.routeName, true);
					},
					layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.USER_ACCOUNT_GROUP_LIST.routeName, null, activeItemlabel));
			}

			// Highlights
			if (BC.utils.BehaviorUtils.isEnabled(userActionPermissions.viewHighlightListPermissionLevel)) {
				adminMenu.push(createSubMenuButton(
					SDSC.i18n.text.HIGHLIGHTS,
					function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.HIGHLIGHT_LIST.routeName, true);
					},
					layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.HIGHLIGHT_LIST.routeName, null, activeItemlabel));
			}

			if (userActionPermissions.generateUserListReportPermissionLevel === cPermissionLevel.ENABLED.name) {
				adminMenu.push(createSubMenuButton(SDSC.i18n.text.VERKAUFER_EXPORT, function () {
					BC.utils.ResourceUtils.generateAndDownloadDocument({
						refreshType: 'wait',
						isModern: true,
						requestConfig: {
							url: 'participation/readUserListReportAsyncProcess.json'
						}
					}, true);
				}, layout, hiddenVmName, null, null, activeItemlabel));
			}

			/* Community Notification Mailing List */

			if (BC.utils.BehaviorUtils.isEnabled(userActionPermissions.viewCommunityNotificationMailingListPermissionLevel)) {
				adminMenu.push(createSubMenuButton(
					SDSC.i18n.text.E_MAIL_NOTIFICATION_TAGESREPORT,
					function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMMUNITY_NOTIFICATION_MAILING_LIST.routeName, true);
					},
					layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.COMMUNITY_NOTIFICATION_MAILING_LIST.routeName, null, activeItemlabel));
			}

			/* Quartz */

			if (BC.utils.BehaviorUtils.isEnabled(userActionPermissions.viewQuartzJobListPermissionLevel)) {
				adminMenu.push(createSubMenuButton(
					SDSC.i18n.text.QUARTZ_JOBS,
					function () {
						me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.QUARTZ_JOB_LIST.routeName, true);
					},
					layout, hiddenVmName, SDSC.EnumMetadata.view.ViewType.constants.QUARTZ_JOB_LIST.routeName, null, activeItemlabel));
			}

			if (layout === 'vertical') {
				adminMenu.forEach(function (button) {
					button.cls = button.cls + ' level-2-button'
				});
			}

			return adminMenu
		};

		var adminMenu = getAdminSubMenu();
		if (adminMenu.length > 0) {
			this.add({
				xtype: 'sdscMainMenuButton',
				text: SDSC.i18n.text.ADMINISTRATOR,
				itemId: 'admin-button',
				arrowVisible: false,
				menu: {
					xtype: 'menu',
					cls: 'sdsc-aligned-menu',
					hidden: true,
					listeners: {
						beforeShow: function (cmp) {
							var vm = cmp.lookupViewModel(),
								btn = cmp.up();

							if (vm.get('menuLayout') === 'vbox') {
								if (vm.get('adminVerticalSubMenuHidden') === false) {
									vm.set('adminVerticalSubMenuHidden', true);


									btn.removeCls('button-vertical-menu-expanded');
								} else {
									vm.set('adminVerticalSubMenuHidden', false);
									btn.addCls('button-vertical-menu-expanded');
								}
							}

							return vm.get('menuLayout') === 'hbox'
						}
					},
					items: getAdminSubMenu('horizontal', 'adminVerticalSubMenuHidden') // add items to button menu for horizontalLayout
				}
			});

			this.add(getAdminSubMenu('vertical', 'adminVerticalSubMenuHidden', SDSC.i18n.text.KEY98));
		}

		this.add({
			flex: 1
		});
	}
});