/**
 * Scoring Group Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 03.08.2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.ScoringGroupBrowseTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsScoringGroupBrowseTabController------',

    requires: [
        'BC.utils.BehaviorUtils',
        'PSAFS.modelGen.protocol.scoring.ScoringGroupBrowseViewOTOModel'
    ],

    onRefresh: function () {
        const store = this.getViewModel().getStore('gridStore');

        if (store) {
            store.reload();
        }
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {Object} data  {
     */
    onGridStoreResponseData: function (store, data) {
        const vm = this.getViewModel(),
            /** @type {PSAFS.protocol.scoring.ScoringGroupBrowseViewOTO} */
            d = data.data;

        vm.set(PSAFS.modelGen.protocol.scoring.ScoringGroupBrowseViewOTOModel.metadata.scoringGroupCreationPermissionLevel.name, d.scoringGroupCreationPermissionLevel);
    },

    onScoringGroupDetail: function (){
        const me = this,
            vm = me.getViewModel(),
            scoringGroupId = vm.get('selectedRecord.scoringGroupId');

        PSAFS.MainTabPanel.openScoringGroupDetailTab(scoringGroupId);
    },

    onScoringGroupCreate: function (){
        PSAFS.MainTabPanel.openScoringGroupDetailTab(null, BC.utils.BehaviorUtils.modes.create);
    },
});