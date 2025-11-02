/**
 * MandantLinkUtils
 *
 * @author adam.dressler
 * @since 11.10.2018
 */
Ext.define('PSAFS.utils.mandant.MandantLinkUtils', {
		requires: [
			'PSAFS.EnumMetadata',
			'PSAFS.view.contact.ContactDetailTab'
		],

		uses: [
			'PSAFS.view.customer.CustomerDetailTab',
			'PSAFS.view.dealer.DealerDetailTab'
		],

		singleton: true,

		/**
		 * @param {PSAFS.common.OtherMandantDataLinkOTO[]} customerLinks
		 * @param {string} target 'CUSTOMER', 'DEALER' or 'CONTACT'
		 * @param {Object} view
		 */
		resolveMandantDataLinks: function (customerLinks, target, view) {
			var userId = BC.User.userId,
				vm = view.getViewModel();

			/**
			 * @param {PSAFS.common.OtherMandantDataLinkOTO} link
			 * */
			var openLinkedDetailTab = function (link) {
				if (target === 'CUSTOMER') {
					openCustomerDetailTab(link);
				} else if (target === 'DEALER') {
					openDealerDetailTab(link);
				} else {
					openContactDetailTab(link);
				}
			};

			/** @param {PSAFS.common.OtherMandantDataLinkOTO} link */
			var openCustomerDetailTab = function (link) {
				PSAFS.MainTabPanel.openTab({
						xtype: 'psafsCustomerDetailTab',
						viewModel: {
							data: {
								customerId: link.linkedDataId,
								mandantContext: link.userContextCode
							}
						}
					},
					link.dontSetActive
				);
			};

			/** @param {PSAFS.common.OtherMandantDataLinkOTO} link */
			var openDealerDetailTab = function (link) {
				PSAFS.MainTabPanel.openTab({
						xtype: 'psafsDealerDetailTab',
						viewModel: {
							data: {
								dealerId: link.linkedDataId,
								mandantContext: link.userContextCode
							}
						}
					},
					link.dontSetActive
				);
			};

			/** @param {PSAFS.common.OtherMandantDataLinkOTO} link */
			var openContactDetailTab = function (link) {
				PSAFS.MainTabPanel.openTab({
						xtype: 'psafsContactDetailTab',
						viewModel: {
							data: {
								dataId: link.linkedDataId,
								mandantContext: link.userContextCode
							}
						}
					},
					link.dontSetActive
				);
			};

			customerLinks.forEach(
				/** @param {PSAFS.common.OtherMandantDataLinkOTO} link */
				function (link) {
					if (link.userLogged) {
						openLinkedDetailTab(link)
					} else {
						var mandantContext = link.userContextCode === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode
							? PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.name
							: link.userContextCode === PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.itemCode
								? PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.name
								: PSAFS.EnumMetadata.system.Mandant.constants.DS.name;

						BC.utils.RequestUtils
							.ajax({
								url: 'login/authorizeUser.json',
								params: {
									userId: userId,
									mandant: mandantContext
								},
								tContext: vm.get('tContext'),
								context: {
									mandantContext: vm.get('mandantContext')
								}
							})
							.then(function (result) {
								if (result.success) {
									openLinkedDetailTab(link);
								}
							}).always(view.setLoading.bind(view, false))
							.done();
					}
				})
		}
	},
	function () {
		PSAFS.CustomerLinkUtils = this;
	}
);