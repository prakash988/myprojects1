/**
 * ForumArticleSearchResultList Widget ViewModel
 *
 * @author petr.darbujan
 * @since 16.01.2019
 */
Ext.define('SDSC.community.widgets.search.ForumArticleSearchResultListWidgetViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscForumArticleSearchResultListWidgetViewModel',

    requires: [
        'BC.data.Store',
        'SDSC.model.community.forum.ForumArticleSearchResultItemModel'
    ],

    stores:{
        searchResultStore: {
            type: 'bcStore',
            model: 'SDSC.model.community.forum.ForumArticleSearchResultItemModel',
            url: 'forum/readForumArticleSearchResult.json',
            proxy: {
                extraParams:{
                    searchPattern: '{searchQuery}'
                }
            }
        }

    },

    data:{
        searchQuery: ''
    }

});