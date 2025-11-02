/**
 * Login Tab View Model
 *
 * @author bretislav.kindl
 * @since 11.08.2022
 */
Ext.define('PSAFS.component.login.LoginTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsLoginTabViewModel',

    // stores: {
    //     roleStore: {
    //         type: 'bcStore',
    //         // autoLoad: true,
    //         model: 'PSAFS.modelGen.session.UserLoginPossibilityOTOModel',
    //         proxy: {
    //             type: 'memory'
    //         }
    //     }
    // },

    data: {
        isConsentGiven: null,
        // corruptedUserRoles: null,
        // invalidUserRoles: null
    }

});