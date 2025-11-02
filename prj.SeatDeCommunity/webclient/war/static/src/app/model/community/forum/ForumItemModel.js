/**
 * ForumItemModel
 * - It supports routing
 *
 * @author petr.darbujan
 * @since 05.02.2019
 */
Ext.define('SDSC.model.community.forum.ForumItemModel', {
    extend: 'SDSC.modelGen.community.forum.ForumItemOTOModel',

    requires: [
        'SDSC.modelGen.community.forum.ForumItemOTOModel'
    ],

    uses: [
        'Ext.util.Base64'
    ],

    toUrl: function () {
        return 'forum/' + Ext.util.Base64.encode(Ext.JSON.encode({ forumId: this.getId() }));
    },

    idProperty: SDSC.modelGen.community.forum.ForumItemOTOModel.metadata.forumId.name
});