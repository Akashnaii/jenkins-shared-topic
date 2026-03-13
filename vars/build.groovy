def call(String url , String brnach){
echo "this is a clone stage"
git url: "${url}",
branch: "${branch}"
echo "success the clone"
}
