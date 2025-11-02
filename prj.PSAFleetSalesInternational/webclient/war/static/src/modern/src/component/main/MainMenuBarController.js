/**
 * Main Menu Bar Controller
 *
 * @author bretislav.kindl
 * @since 15.08.2022
 */
Ext.define('PSAFS.component.main.MainMenuBarController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsMainMenuBarController',

    requires: [
        'BC.utils.RequestUtils',
        'PSAFS.i18n',
        'PSAFS.modelGen.session.UserSessionInfoOTOModel'
    ],

    onRefresh: function(){
    },

    onLogout: function () {

        var me = this,
            mUserSessionInfoOTO = PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata;

        BC.Msg.confirm('Logout', 'Do you want to log out?', function (btn) {

                if (btn === 'yes') {

                    // logout user
                    BC.utils.RequestUtils
                        .ajax({
                            url: 'login/logout.json',
                            method: 'GET'
                        })
                        .then(function (result) {
                            if (result.success) {
                                location.reload();
                            }
                        })
                        .done();

                    // FF does not allow to close user windows even using the following hack. Only logout takes place then.
                    if (!Ext.isGecko
                        && (BC.User[mUserSessionInfoOTO.isDealerUser.name] === true || BC.User[mUserSessionInfoOTO.isDealerUser.name] === "true")) {

                        // The window can be closed by JS only if it has been opened by JS...
                        window.open('', '_self', '');
                        window.close();
                    }
                }
            }, me
        );
    },

    onLanguageMenuShow: function (menu){
        const me = this;
        if(menu.getItems().items.length === 0){
            BC.utils.RequestUtils
                .ajax({
                    url: 'system/readAvailableLanguageList.json'
                })
                .then(function (result) {
                    if (result.success) {
                        let btnList = [];
                        result.data.forEach((item)=>{
                            let newBtn = {
                                text: item.text,
                                iconCls: 'psafs-flag-icon-' + item.code,
                                handler: function(){
                                    me.changeLocation(item);
                                }
                            };
                            btnList.push(newBtn);
                        })
                        menu.add(btnList);
                    }
                })
                .done();
        }
    },

    changeLocation: function (selectedLanguage){
        Ext.Ajax.request({
            url: 'system/changeUserLanguage.json',
            method: 'POST',
            params: {
                languageId: selectedLanguage.id
            },
            callback: function () {
                location.reload();
            }
        });
    }
});