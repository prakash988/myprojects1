/**
 * MainController
 *
 * @author Sreeraj Rajappan
 * @since 15-11-2018
 * @modern
 */
Ext.define('SDSC.view.main.MainController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.sdscMainController',

    requires: [
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.i18n'
		//'SDSC.view.SearchResultView'
	],

    onAdded: function () {
        var v = this.getView(),
            vm = this.getViewModel(),
            userProfileAvatar = v.lookupReference('userProfileAvatar'),
            /**
             * @type {SDSC.session.UserSessionInfoOTO}
             */
            userSessionInfo = vm.get('userSessionInfo');

        userProfileAvatar.setImageId(userSessionInfo.memberImageId);
    },

    onHomeClick: function () {
        var me = this;

        me.setActiveCarouselItem(0);
    },

    onCarouselTestClick: function () {
        var me = this;

        me.setActiveCarouselItem(1);
    },

    setActiveCarouselItem: function (index) {
        var me = this,
            v = me.getView(),
            mainContainer = v.down('sdscMainBodyBar'),
            carouselItems = mainContainer.getItems();

        mainContainer.setActiveItem(index);
        carouselItems.each(function (item) {
            if (mainContainer.getActiveItem() !== item) {
                item.setIsActivated(false);
            }
        });

    },
    onLogout: function () {

        var me = this;

        BC.Msg.confirm(SDSC.i18n.text.ENDE, SDSC.i18n.text.MOCHTEN_SIE_WIRKLICH_ABGEMELDET_WERDEN_, function (btn) {

                if (btn === 'yes') {

                    // logout user
                    me.logoutFromApplication();

                    // FF does not allow to close user windows even using the following hack. Only logout takes place then.
                    // if (!Ext.isGecko) {
                    //
                    // 	// The window can be closed by JS only if it has been opened by JS...
                    // 	window.open('', '_self', '');
                    // 	window.close();
                    // }
                }
            }
        );
    },


	logoutFromApplication: function (closeWindow) {
		var v = this.getView(),
			logoutFunction = function () {

				BC.utils.RequestUtils
					.ajax({
						url: 'login/logout.json',
						method: 'GET'
					})
					.then(function () {
						if (!Ext.isGecko && !Ext.isChrome && closeWindow) {
							window.open('', '_self', '');
							window.close();

						}
						BC.utils.MessageUtils.showMsgBox({
							type: BC.utils.MessageUtils.types.INFO,
							msg: SDSC.i18n.text.SIE_WURDEN_ABGEMELDET
						});
					})
					.done();
			};
		v.removeAll(true);
		logoutFunction();
	},
    onAdminCommand: function () {
        this.getView().getAdministrationConsoleDialog().show();
    }
});
