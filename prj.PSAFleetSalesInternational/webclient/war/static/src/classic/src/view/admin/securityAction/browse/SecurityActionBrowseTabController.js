/**
 * Security Action browse tab Controller
 *
 * @author ilja.meleskevic
 * @since 20/07/2023
 */
Ext.define('PSAFS.view.admin.securityAction.browse.SecurityActionBrowseTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsSecurityActionBrowseTabController',

    requires: [
        'BC.utils.ClassicGridUtils',
        'PSAFS.IconClassMap'
    ],

        uses: [
            'BC.utils.MessageUtils',
        ],

        onRefresh: function () {
            this.getStore('gridStore').reload();
        },

        onDetailClick: function () {
            BC.utils.MessageUtils.showNotYetImplementedWarning()
        },

        onNewClick: function (){
            BC.utils.MessageUtils.showNotYetImplementedWarning()
        },



    /**
     *
     * @param {BC.data.GridStore} store
     * @param {BC.modelGen.request.RequestResponseOTOModel} data
     */
    onGridStoreResponseData: function (store, data) {

        /** @type {PSAFS.admin.system.SecurityActionBrowseViewOTO} */
        const d = data.data.data;

        this.getViewModel().set('applicationVersion', data.data.applicationVersion);

        d.forEach((securityActionName) => {
            const userRoleValueMap = securityActionName.userRoleValueMap;
            for (const userRoleValue in userRoleValueMap) {
                securityActionName[`${userRoleValue}`] = `${userRoleValueMap[userRoleValue]}`;
            }
        })
    },

    /**
     *
     * @param cmp
     * @param modifiedColumns
     * @param {PSAFS.system.SecurityActionGridConfigurationOTO} modificationConfig
     */

    beforeSecurityActionGridReconfigure: function (cmp, modifiedColumns, modificationConfig) {

           const me = this,
                fieldDefinitionList = modificationConfig.fieldDefinitionList,
                getCol = BC.utils.ClassicGridUtils.getColumnByType;

            for (let i = 0; i < fieldDefinitionList.length; i++) {
                const fieldDefinitionListItem = fieldDefinitionList[i];

                modifiedColumns.push(
                       getCol({
                           text: fieldDefinitionListItem.displayName,
                           tooltip: fieldDefinitionListItem.tooltip,
                           metadata: {
                               dataType: fieldDefinitionListItem.dataType,
                               name: fieldDefinitionListItem.systemName
                           },
                           cellTooltip: true,
                           width: fieldDefinitionListItem.width,
                           iconOnly: true,
                           iconMapper: PSAFS.IconClassMap,
                       })
                )

                if (fieldDefinitionListItem.filterable === false) {
                    modifiedColumns[i].filter = null;
                }

            }
    },

    onAppVersionSelect: function (cmp, record){
        if (!cmp.hasFocus) {
            return;
        }
        const me = this,
            vm = me.getViewModel(),
            gridStore = vm.getStore('gridStore');
        if(gridStore && record){
            gridStore.reload({
                params: {
                    applicationVersionId: record.getId()
                }
            });
        }
    }
});